package com.bank;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountTest {
    @Test
    public void testDeposit() {
        // Khởi tạo tài khoản với số dư 100
        CheckingAccount acc = new CheckingAccount(123456L, 100.0);

        // Cố tình nạp thêm 50
        acc.deposit(50.0);

        // Kỳ vọng số dư cuối là 150
        assertEquals(150.0, acc.getBalance(), "Số dư sau khi nạp tiền phải là 150.0");
    }
}