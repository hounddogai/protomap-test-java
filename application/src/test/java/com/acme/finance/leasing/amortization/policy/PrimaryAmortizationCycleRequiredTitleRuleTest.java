package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAmortizationCycleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimaryAmortizationCycleRequiredTitleRule rule = new PrimaryAmortizationCycleRequiredTitleRule("primary amortization cycle needs this field");
        PrimaryAmortizationCycle item = PrimaryAmortizationCycles.newPrimaryAmortizationCycle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
