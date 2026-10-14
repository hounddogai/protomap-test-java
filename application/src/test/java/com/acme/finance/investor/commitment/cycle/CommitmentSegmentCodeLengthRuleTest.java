package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CommitmentSegmentCodeLengthRule rule = new CommitmentSegmentCodeLengthRule(255);
        CommitmentSegment item = CommitmentSegments.newCommitmentSegment("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
