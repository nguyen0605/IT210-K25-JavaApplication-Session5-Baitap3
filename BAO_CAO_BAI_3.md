# Bài 3: Module cập nhật thông tin thực đơn

## Luồng dữ liệu

```text
Người dùng nhấn "Chỉnh sửa" ở danh sách
        |
        v
GET /bai3/edit/{id}
        |
        v
AdminDishController nhận id
        |
        v
AdminDishService.findById(id)
        |
        +-- Tìm thấy: đưa Dish vào Model với key "dish"
        |             trả về view bai3/edit-dish.html
        |
        +-- Không tìm thấy: redirect về /bai3/dishes
                         kèm thông báo "Không tìm thấy món ăn yêu cầu!"
```

Khi submit form:

```text
POST /bai3/edit/{id}
        |
        v
Spring binding form vào @ModelAttribute("dish")
        |
        v
AdminDishService.update(dish)
        |
        v
redirect:/bai3/dishes
```

## Biểu thức Thymeleaf sử dụng

| Biểu thức | Mục đích |
| --- | --- |
| `th:object="${dish}"` | Gắn form với đối tượng món ăn |
| `th:field="*{id}"` | Binding ID |
| `th:field="*{name}"` | Binding tên món |
| `th:field="*{price}"` | Binding giá |
| `th:field="*{available}"` | Binding trạng thái |
| `@{|/bai3/edit/${dish.id}|}` | Tạo URL động theo ID |

Các đường dẫn chính:

```text
/bai3/dishes
/bai3/edit/{id}
```
