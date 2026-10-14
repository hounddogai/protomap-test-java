package com.acme.finance.credit.collateral.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCollateralSegmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BatchedCollateralSegmentNameLengthRule rule = new BatchedCollateralSegmentNameLengthRule(64);
        BatchedCollateralSegment item = BatchedCollateralSegments.newBatchedCollateralSegment("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
