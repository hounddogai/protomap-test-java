package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentTargetSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        CommitmentTargetSummaryLengthRule rule = new CommitmentTargetSummaryLengthRule(3600);
        CommitmentTarget item = CommitmentTargets.newCommitmentTarget("x", "y");
        item.setSummary("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
