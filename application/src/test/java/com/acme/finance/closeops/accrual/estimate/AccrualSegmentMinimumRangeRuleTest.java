package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualSegmentMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        AccrualSegmentMinimumRangeRule rule = new AccrualSegmentMinimumRangeRule(0.4, 4091.4);
        AccrualSegment item = AccrualSegments.newAccrualSegment("x", "y");
        item.setMinimum(4092.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
