package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedBillingSegmentExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        WeightedBillingSegmentExpiresAtRangeRule rule = new WeightedBillingSegmentExpiresAtRangeRule(32, 1000);
        WeightedBillingSegment item = WeightedBillingSegments.newWeightedBillingSegment("x", "y");
        item.setExpiresAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
