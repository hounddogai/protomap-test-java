package com.acme.finance.investor.commitment.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentGroupStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        CommitmentGroupStartsAtRangeRule rule = new CommitmentGroupStartsAtRangeRule(80, 86400);
        CommitmentGroup item = CommitmentGroups.newCommitmentGroup("x", "y");
        item.setStartsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
