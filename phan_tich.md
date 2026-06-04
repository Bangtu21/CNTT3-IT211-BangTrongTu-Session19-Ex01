- Nguyên nhân người dùng phải đăng nhập lại chỉ sau khoảng 30 giây nằm ở dòng 
cấu hình thời gian hết hạn của Access Token:
    - private final long ACCESS_TOKEN_EXPIRATION_MS = TimeUnit.SECONDS.toMillis(30);
- Dòng lệnh này sử dụng TimeUnit.SECONDS.toMillis(30) để chuyển đổi 30 giây sang mili giây
- Khi phương thức generateAccessToken() được gọi, token sẽ hết hạn sau đúng 30 giây kể từ thời điểm được tạo.
- Khi người dùng gửi yêu cầu đến các API được bảo vệ sau thời gian này, phương thức:
  - validateToken(token) sẽ phát hiện token đã hết hạn và trả về false, khiến người dùng phải đăng nhập lại.
    Trong khi đó, yêu cầu nghiệp vụ quy định Access Token phải có thời hạn 15 phút, tương đương: 900000ms
==> Do cấu hình sai nên thời gian sống của token là 30 giây thay vì 15 phút