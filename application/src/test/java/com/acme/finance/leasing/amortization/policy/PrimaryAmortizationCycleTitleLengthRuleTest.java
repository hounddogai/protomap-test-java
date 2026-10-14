package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAmortizationCycleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PrimaryAmortizationCycleTitleLengthRule rule = new PrimaryAmortizationCycleTitleLengthRule(255);
        PrimaryAmortizationCycle item = PrimaryAmortizationCycles.newPrimaryAmortizationCycle("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
