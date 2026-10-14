package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentScheduleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CommitmentScheduleRequiredNameRule rule = new CommitmentScheduleRequiredNameRule("commitment schedule needs an entry");
        CommitmentSchedule item = CommitmentSchedules.newCommitmentSchedule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
