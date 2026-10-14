package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentScheduleEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        CommitmentScheduleEndsAtRangeRule rule = new CommitmentScheduleEndsAtRangeRule(32, 86400);
        CommitmentSchedule item = CommitmentSchedules.newCommitmentSchedule("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
