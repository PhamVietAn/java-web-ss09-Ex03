### 1. Chọn công cụ: Cookie hay Session?

→ Chọn: Cookie

### Lý do:
- Cookie được lưu trên trình duyệt client
- Có thể thiết lập thời gian sống (30 ngày)
- Vẫn tồn tại kể cả khi người dùng tắt trình duyệt hoặc tắt máy

### Không dùng Session vì:
- Session lưu ở server
- Bị mất khi người dùng đóng trình duyệt
- Không đáp ứng yêu cầu "ghi nhớ 30 ngày"

---

### 2. Cách chặn XSS (Hacker đọc document.cookie)

### Nguy cơ:
- Hacker dùng JavaScript: document.cookie để đọc cookie

### Giải pháp:
- Thiết lập cờ HttpOnly cho Cookie

### Ý nghĩa:
- Khi HttpOnly = true:
  → JavaScript không thể truy cập cookie
  → Ngăn chặn đánh cắp dữ liệu qua XSS

### Ngoài ra:
- Có thể thêm Secure (nếu dùng HTTPS)
- Và SameSite để tăng bảo mật