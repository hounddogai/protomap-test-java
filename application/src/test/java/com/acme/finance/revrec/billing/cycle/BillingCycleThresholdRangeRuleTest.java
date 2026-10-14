package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingCycleThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        BillingCycleThresholdRangeRule rule = new BillingCycleThresholdRangeRule(8.9, 2046.2);
        BillingCycle item = BillingCycles.newBillingCycle("x", "y");
        item.setThreshold(2047.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
