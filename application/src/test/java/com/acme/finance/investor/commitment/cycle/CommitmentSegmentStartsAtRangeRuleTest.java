package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentSegmentStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        CommitmentSegmentStartsAtRangeRule rule = new CommitmentSegmentStartsAtRangeRule(16, 86400);
        CommitmentSegment item = CommitmentSegments.newCommitmentSegment("x", "y");
        item.setStartsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
