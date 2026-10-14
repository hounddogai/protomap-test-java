package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentScoreCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        CommitmentScoreCostCenterLengthRule rule = new CommitmentScoreCostCenterLengthRule(3600);
        CommitmentScore item = CommitmentScores.newCommitmentScore("x", "y");
        item.setCostCenter("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
