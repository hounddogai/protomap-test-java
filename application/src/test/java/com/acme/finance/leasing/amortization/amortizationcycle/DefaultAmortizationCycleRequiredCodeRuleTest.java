package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultAmortizationCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultAmortizationCycleRequiredCodeRule rule = new DefaultAmortizationCycleRequiredCodeRule("default amortization cycle needs a value");
        DefaultAmortizationCycle item = DefaultAmortizationCycles.newDefaultAmortizationCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
