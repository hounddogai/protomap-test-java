package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCashPositionOverrideSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        BatchedCashPositionOverrideSegmentLengthRule rule = new BatchedCashPositionOverrideSegmentLengthRule(3600);
        BatchedCashPositionOverride item = BatchedCashPositionOverrides.newBatchedCashPositionOverride("x", "y");
        item.setSegment("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
