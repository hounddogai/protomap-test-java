package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCollateralSegmentRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        BatchedCollateralSegmentRetriesRangeRule rule = new BatchedCollateralSegmentRetriesRangeRule(3600, 86400);
        BatchedCollateralSegment item = BatchedCollateralSegments.newBatchedCollateralSegment("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
