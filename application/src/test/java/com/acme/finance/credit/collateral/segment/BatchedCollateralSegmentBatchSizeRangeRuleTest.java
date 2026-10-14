package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCollateralSegmentBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        BatchedCollateralSegmentBatchSizeRangeRule rule = new BatchedCollateralSegmentBatchSizeRangeRule(80, 86400);
        BatchedCollateralSegment item = BatchedCollateralSegments.newBatchedCollateralSegment("x", "y");
        item.setBatchSize(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
