package com.acme.finance.investor.commitment.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentTierEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        CommitmentTierEndsAtRangeRule rule = new CommitmentTierEndsAtRangeRule(32, 64);
        CommitmentTier item = CommitmentTiers.newCommitmentTier("x", "y");
        item.setEndsAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
