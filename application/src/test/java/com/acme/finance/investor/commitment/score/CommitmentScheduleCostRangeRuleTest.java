package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentScheduleCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        CommitmentScheduleCostRangeRule rule = new CommitmentScheduleCostRangeRule(1.7, 1865.4);
        CommitmentSchedule item = CommitmentSchedules.newCommitmentSchedule("x", "y");
        item.setCost(1866.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
