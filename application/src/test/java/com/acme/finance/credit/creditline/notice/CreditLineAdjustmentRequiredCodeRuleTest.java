package com.acme.finance.credit.creditline.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CreditLineAdjustmentRequiredCodeRule rule = new CreditLineAdjustmentRequiredCodeRule("credit line adjustment needs a value");
        CreditLineAdjustment item = CreditLineAdjustments.newCreditLineAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
