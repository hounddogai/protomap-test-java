package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentSegmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CommitmentSegmentRequiredLabelRule rule = new CommitmentSegmentRequiredLabelRule("commitment segment needs this field");
        CommitmentSegment item = CommitmentSegments.newCommitmentSegment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
