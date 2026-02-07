Item Management REST API

Technologies Used:
- Java
- Spring Boot
- REST API
- In-Memory Storage (ArrayList)

How To Run:
1. Clone repository
2. Open in IDE
3. Run ItemApiApplication.java
4. Access APIs via Postman or browser

Endpoints:

POST /items
Add new item

GET /items/{id}
Get item by ID
Add Item
POST /items  
Request Body:
```json
{
  "id": 1,
  "name": "Laptop",
  "description": "Gaming Laptop"
}
