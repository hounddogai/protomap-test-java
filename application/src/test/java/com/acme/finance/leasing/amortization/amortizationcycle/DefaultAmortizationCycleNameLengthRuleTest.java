package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultAmortizationCycleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        DefaultAmortizationCycleNameLengthRule rule = new DefaultAmortizationCycleNameLengthRule(16);
        DefaultAmortizationCycle item = DefaultAmortizationCycles.newDefaultAmortizationCycle("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
