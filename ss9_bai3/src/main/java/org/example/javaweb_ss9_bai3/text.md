# Phần 1 - Báo cáo phân tích (I/O) và thiết kế giải pháp

## 1. Công cụ cần dùng

Trong bài toán này cần dùng **Cookie**, không dùng **Session**.

### Lý do chọn Cookie
Yêu cầu nghiệp vụ là hệ thống phải nhớ giao diện Sáng/Tối ít nhất 30 ngày, kể cả khi người dùng:
- tắt trình duyệt
- tắt máy tính
- truy cập lại vào ngày hôm sau

Cookie phù hợp vì nó được lưu trực tiếp trên trình duyệt của người dùng và có thể thiết lập thời gian sống cụ thể, ví dụ 30 ngày.

### Vì sao không dùng Session
Session chỉ tồn tại trong thời gian phiên làm việc của người dùng trên server.  
Khi người dùng đóng trình duyệt hoặc session hết hạn, dữ liệu có thể bị mất.

Do đó, Session không phù hợp với yêu cầu “ghi nhớ giao diện trong 30 ngày”.

---

## 2. Cách chặn bẫy dữ liệu XSS

Kẻ tấn công có thể chèn mã JavaScript độc hại để truy cập:

document.cookie

nếu cookie không được bảo vệ.

Để giảm rủi ro này, cần bật cờ:

**HttpOnly**

### Ý nghĩa của HttpOnly
Khi cookie có cờ HttpOnly:
- JavaScript phía client không thể đọc cookie
- mã độc XSS không thể lấy giá trị cookie qua document.cookie

Nhờ đó, hacker khó đánh cắp hoặc sửa đổi cookie hơn.

---

## 3. Kết luận

- Công cụ cần dùng: **Cookie**
- Không dùng Session vì Session không giữ dữ liệu lâu sau khi người dùng tắt trình duyệt
- Để chống XSS đọc cookie qua JavaScript, cần bật cờ **HttpOnly**