package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultAmortizationCycleMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        DefaultAmortizationCycleMinimumRangeRule rule = new DefaultAmortizationCycleMinimumRangeRule(4.0, 2492.9);
        DefaultAmortizationCycle item = DefaultAmortizationCycles.newDefaultAmortizationCycle("x", "y");
        item.setMinimum(2494.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
