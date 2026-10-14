package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentSegmentThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        CommitmentSegmentThresholdRangeRule rule = new CommitmentSegmentThresholdRangeRule(6.0, 1228.0);
        CommitmentSegment item = CommitmentSegments.newCommitmentSegment("x", "y");
        item.setThreshold(1229.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
