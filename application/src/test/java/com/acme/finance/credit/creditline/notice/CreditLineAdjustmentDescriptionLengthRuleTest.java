package com.acme.finance.credit.creditline.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineAdjustmentDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        CreditLineAdjustmentDescriptionLengthRule rule = new CreditLineAdjustmentDescriptionLengthRule(64);
        CreditLineAdjustment item = CreditLineAdjustments.newCreditLineAdjustment("x", "y");
        item.setDescription("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
