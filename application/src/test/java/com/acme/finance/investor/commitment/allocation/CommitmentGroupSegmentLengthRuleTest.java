package com.acme.finance.investor.commitment.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentGroupSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        CommitmentGroupSegmentLengthRule rule = new CommitmentGroupSegmentLengthRule(1000);
        CommitmentGroup item = CommitmentGroups.newCommitmentGroup("x", "y");
        item.setSegment("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
