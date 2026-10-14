package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultAmortizationCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultAmortizationCycleCodeLengthRule rule = new DefaultAmortizationCycleCodeLengthRule(80);
        DefaultAmortizationCycle item = DefaultAmortizationCycles.newDefaultAmortizationCycle("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
