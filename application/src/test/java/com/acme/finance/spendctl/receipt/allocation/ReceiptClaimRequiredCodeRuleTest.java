package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ReceiptClaimRequiredCodeRule rule = new ReceiptClaimRequiredCodeRule("receipt claim needs this field");
        ReceiptClaim item = ReceiptClaims.newReceiptClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
