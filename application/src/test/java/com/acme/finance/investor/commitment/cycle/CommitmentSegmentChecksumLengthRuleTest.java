package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentSegmentChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        CommitmentSegmentChecksumLengthRule rule = new CommitmentSegmentChecksumLengthRule(255);
        CommitmentSegment item = CommitmentSegments.newCommitmentSegment("x", "y");
        item.setChecksum("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
