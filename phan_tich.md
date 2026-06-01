Nguyên nhân tài khoản user vẫn truy cập được /admin/orders là do cấu hình hiện tại chỉ kiểm tra đã đăng nhập hay chưa:
.anyRequest().authenticated()
Người đã đăng nhập được phép truy cập mọi URL chưa được khai báo trước đó.

Trong cấu hình hiện tại:
.requestMatchers("/").permitAll()
.anyRequest().authenticated()
chỉ có / được mở công khai.
Đường dẫn: /admin/orders
không có quy tắc riêng kiểm tra role ADMIN, nên khi người dùng user đăng nhập thành công thì Spring Security chỉ thấy người đó đã được xác thực (authenticated) và cho phép truy cập.