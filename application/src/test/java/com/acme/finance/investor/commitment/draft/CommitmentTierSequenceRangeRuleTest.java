package com.acme.finance.investor.commitment.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentTierSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        CommitmentTierSequenceRangeRule rule = new CommitmentTierSequenceRangeRule(80, 255);
        CommitmentTier item = CommitmentTiers.newCommitmentTier("x", "y");
        item.setSequence(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
