package com.acme.finance.credit.creditline.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CreditLineAdjustmentCodeLengthRule rule = new CreditLineAdjustmentCodeLengthRule(3600);
        CreditLineAdjustment item = CreditLineAdjustments.newCreditLineAdjustment("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
