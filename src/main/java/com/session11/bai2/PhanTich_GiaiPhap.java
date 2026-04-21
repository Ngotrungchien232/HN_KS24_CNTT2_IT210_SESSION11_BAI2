package com.session11.bai2;

import org.apache.el.util.Validation;

import javax.swing.*;

public class PhanTich_GiaiPhap {
}

//Lý do là vì Spring Boot sử dụng cơ chế Dependency Management
//        (Quản lý thư viện tập trung) thông qua một khái niệm gọi là BOM (Bill of Materials).
//
//Nguyên lý hoạt động: Khi bạn khai báo phiên bản gốc của Spring Boot ở đầu file build.gradle
//        (ví dụ bản 3.2.0), Spring Boot đã ngầm tích hợp sẵn một "bảng tra cứu". Trong bảng đó cấu hình sẵn phiên bản của hàng trăm thư viện
//        (Validation, Jackson, Hibernate...) đã được test và đảm bảo tương thích 100% với nhau.
//
//Lợi ích: Giúp lập trình viên tránh được "địa ngục xung đột thư viện"
//        (Dependency Hell). Bạn không phải đau đầu tự kiểm tra xem thư viện A bản 2.0 có chạy ổn định với thư viện B bản 3.1 hay không.
