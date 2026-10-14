package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationAdjustmentCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        AmortizationAdjustmentCategoryLengthRule rule = new AmortizationAdjustmentCategoryLengthRule(1000);
        AmortizationAdjustment item = AmortizationAdjustments.newAmortizationAdjustment("x", "y");
        item.setCategory("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
