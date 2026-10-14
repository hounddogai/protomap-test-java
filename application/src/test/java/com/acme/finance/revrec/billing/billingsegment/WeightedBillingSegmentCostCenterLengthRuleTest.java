package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedBillingSegmentCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        WeightedBillingSegmentCostCenterLengthRule rule = new WeightedBillingSegmentCostCenterLengthRule(3600);
        WeightedBillingSegment item = WeightedBillingSegments.newWeightedBillingSegment("x", "y");
        item.setCostCenter("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
