package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentScheduleScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        CommitmentScheduleScoreRangeRule rule = new CommitmentScheduleScoreRangeRule(7.8, 4490.5);
        CommitmentSchedule item = CommitmentSchedules.newCommitmentSchedule("x", "y");
        item.setScore(4492.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
