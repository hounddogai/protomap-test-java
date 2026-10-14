package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAmortizationCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryAmortizationCycleRequiredCodeRule rule = new PrimaryAmortizationCycleRequiredCodeRule("primary amortization cycle needs a value");
        PrimaryAmortizationCycle item = PrimaryAmortizationCycles.newPrimaryAmortizationCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
