package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationTierLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AmortizationTierLabelLengthRule rule = new AmortizationTierLabelLengthRule(32);
        AmortizationTier item = AmortizationTiers.newAmortizationTier("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
