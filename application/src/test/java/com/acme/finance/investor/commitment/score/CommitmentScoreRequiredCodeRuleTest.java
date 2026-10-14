package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentScoreRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CommitmentScoreRequiredCodeRule rule = new CommitmentScoreRequiredCodeRule("commitment score needs a value");
        CommitmentScore item = CommitmentScores.newCommitmentScore("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
