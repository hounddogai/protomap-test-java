package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentScheduleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CommitmentScheduleNameLengthRule rule = new CommitmentScheduleNameLengthRule(86400);
        CommitmentSchedule item = CommitmentSchedules.newCommitmentSchedule("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
