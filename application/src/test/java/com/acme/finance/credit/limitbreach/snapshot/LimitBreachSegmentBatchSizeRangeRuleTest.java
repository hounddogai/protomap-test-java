package com.acme.finance.credit.limitbreach.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachSegmentBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        LimitBreachSegmentBatchSizeRangeRule rule = new LimitBreachSegmentBatchSizeRangeRule(32, 3600);
        LimitBreachSegment item = LimitBreachSegments.newLimitBreachSegment("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
