1. Định nghĩa Input / Output:
- Input: Các tham số nghiệp vụ (số tiền amount, người nhận toUser) và chuỗi mã xác thực `otp`.
- Output: Thông báo thực hiện giao dịch thành công, HOẶC báo lỗi văng ra Exception nếu OTP sai/rỗng.

2. Tại sao dùng Custom Annotation lại tối ưu hơn dùng Pointcut quét tên hàm?
- Giải quyết sự lộn xộn: Quét theo tên (ví dụ: quét tất cả hàm bắt đầu bằng `add*` hay `transfer*`) rất rủi ro. Nhỡ dev viết một hàm tên là `transferDataToLocal()` không liên quan đến tiền nhưng vẫn bị bắt nhập OTP thì sao?
- Tính chủ động (Declarative): Custom Annotation đóng vai trò như một "nhãn dán". Ta muốn hàm nào bị kiểm tra bảo mật, ta chỉ việc "dán nhãn" `@RequiresOTP` lên hàm đó. Điều này giúp hệ thống cực kỳ linh hoạt, code tự minh chứng cho chức năng của nó và không bao giờ bị nhận diện nhầm.