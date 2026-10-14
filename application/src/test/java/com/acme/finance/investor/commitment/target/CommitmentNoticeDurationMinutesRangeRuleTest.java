package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentNoticeDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        CommitmentNoticeDurationMinutesRangeRule rule = new CommitmentNoticeDurationMinutesRangeRule(64, 1000);
        CommitmentNotice item = CommitmentNotices.newCommitmentNotice("x", "y");
        item.setDurationMinutes(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
