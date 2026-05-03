from fastapi import FastAPI, HTTPException
from pydantic import BaseModel
from litellm import completion

app = FastAPI()

MODEL = "groq/llama-3.3-70b-versatile"
# MODEL = "anthropic/claude-sonnet-4-6"
# MODEL = "openai/gpt-4o"


class QuestionRequest(BaseModel):
    question: str


class AnswerResponse(BaseModel):
    answer: str


@app.post("/ask")
async def ask(request: QuestionRequest) -> AnswerResponse:
    try:
        response = completion(
            model=MODEL,
            messages=[{"role": "user", "content": request.question}]
        )
        return AnswerResponse(answer=response.choices[0].message.content)
    except Exception as e:
        print(f"Error: {e}")
        raise HTTPException(status_code=500, detail=str(e))
