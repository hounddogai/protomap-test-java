package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCollateralSegmentExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        BatchedCollateralSegmentExpiresAtRangeRule rule = new BatchedCollateralSegmentExpiresAtRangeRule(255, 1000);
        BatchedCollateralSegment item = BatchedCollateralSegments.newBatchedCollateralSegment("x", "y");
        item.setExpiresAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
