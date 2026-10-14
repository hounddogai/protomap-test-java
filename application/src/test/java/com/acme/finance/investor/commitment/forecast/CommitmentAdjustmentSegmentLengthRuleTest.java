package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentAdjustmentSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        CommitmentAdjustmentSegmentLengthRule rule = new CommitmentAdjustmentSegmentLengthRule(16);
        CommitmentAdjustment item = CommitmentAdjustments.newCommitmentAdjustment("x", "y");
        item.setSegment("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
