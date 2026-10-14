package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingThresholdWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        BillingThresholdWeightRangeRule rule = new BillingThresholdWeightRangeRule(2.0, 1776.8);
        BillingThreshold item = BillingThresholds.newBillingThreshold("x", "y");
        item.setWeight(1778.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
