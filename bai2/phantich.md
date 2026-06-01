### Phần 1 - Phân tích logic (Tóm tắt)

**1. Sự khác nhau giữa Web truyền thống và REST API**

* **Web truyền thống (Session + Cookie):**

    * Browser tự động gửi Cookie trong mỗi request.
    * Dễ bị tấn công CSRF.
    * Cần CSRF Token để bảo vệ.

* **REST API (JWT/Token):**

    * Client gửi token qua Header (`Authorization: Bearer ...`).
    * Browser không tự động gửi token này.
    * Nguy cơ CSRF rất thấp, thường có thể tắt CSRF.

---

**2. Tại sao không nên tắt CSRF bừa bãi?**

Nếu ứng dụng Web dùng Session/Cookie mà tắt CSRF:

java
.csrf(csrf -> csrf.disable())


thì website độc hại có thể gửi request thay người dùng đã đăng nhập.

Hậu quả:

* Thay đổi dữ liệu trái phép.
* Đổi mật khẩu.
* Xóa dữ liệu.
* Thực hiện các giao dịch không mong muốn.

Vì vậy:

* **Web truyền thống:** nên bật CSRF.
* **REST API stateless dùng JWT/Token:** có thể tắt CSRF an toàn.
