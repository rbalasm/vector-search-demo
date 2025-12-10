# Vector Search Demo

A demo application showcasing vector search capabilities using Spring AI and PGVector.

## Tech Stack
- **JDK 21**: Requires JDK 21 or higher.
- **Spring AI**: Integrates AI features into Spring applications.
- **PGVector**: PostgreSQL extension for efficient vector similarity search.

## Endpoints

### 1. `/load`
- **Method:** POST
- **Description:** Loads documents into the vector store from the `products-100.csv` file located in the `resources/docs` folder.
- **Request Body:** None.
- **Response:** Success message or error details.

### 2. `/search`
- **Method:** GET
- **Description:** Searches for relevant documents based on a query string.
- **Query Parameter:**
  - `query`: The search term to be used for similarity search, e.g., `/search?query=example`.
- **Response:** List of matching document contents.

## PostgreSQL Setup

Run the following command to start a PostgreSQL instance with PGVector:
```dockerfile
docker run --name pgvector-db -p 5432:5432 -e POSTGRES_PASSWORD=postgres -d pgvector/pgvector:pg17
```

## Configuration

The application requires an OpenAI API key to function. Set the `OPENAI_API_KEY` environment variable before starting the application:

```bash
export OPENAI_API_KEY=your_openai_api_key
```

Replace `your_openai_api_key` with your actual OpenAI API key.

## Usage

1. **Start the application** (ensure database is running and configured).
2. **Load documents** via the `/load` endpoint. This will populate the vector store with data from `products-100.csv`.
3. **Search documents** via the `/search` endpoint using a query string.

## Notes

- Ensure your application is configured to connect to the running PostgreSQL instance.
- The vector store uses PGVector for efficient similarity search.
- The `products-100.csv` file should be present in the `resources/docs` folder for the `/load` endpoint to work correctly.

