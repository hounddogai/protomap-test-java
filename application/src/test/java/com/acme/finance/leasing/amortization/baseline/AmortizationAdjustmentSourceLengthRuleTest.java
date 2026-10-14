package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationAdjustmentSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        AmortizationAdjustmentSourceLengthRule rule = new AmortizationAdjustmentSourceLengthRule(1000);
        AmortizationAdjustment item = AmortizationAdjustments.newAmortizationAdjustment("x", "y");
        item.setSource("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
