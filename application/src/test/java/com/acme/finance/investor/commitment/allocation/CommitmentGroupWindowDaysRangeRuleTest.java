package com.acme.finance.investor.commitment.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentGroupWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        CommitmentGroupWindowDaysRangeRule rule = new CommitmentGroupWindowDaysRangeRule(64, 1000);
        CommitmentGroup item = CommitmentGroups.newCommitmentGroup("x", "y");
        item.setWindowDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
