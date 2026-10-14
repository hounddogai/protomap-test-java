package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReceiptClaimCodeLengthRule rule = new ReceiptClaimCodeLengthRule(64);
        ReceiptClaim item = ReceiptClaims.newReceiptClaim("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
