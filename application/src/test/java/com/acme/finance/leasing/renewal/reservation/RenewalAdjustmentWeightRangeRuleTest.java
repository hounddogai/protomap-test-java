package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalAdjustmentWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        RenewalAdjustmentWeightRangeRule rule = new RenewalAdjustmentWeightRangeRule(9.9, 1537.0);
        RenewalAdjustment item = RenewalAdjustments.newRenewalAdjustment("x", "y");
        item.setWeight(1538.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
