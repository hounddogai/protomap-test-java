package com.acme.finance.investor.commitment.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CommitmentTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CommitmentTierRequiredCodeRule rule = new CommitmentTierRequiredCodeRule("commitment tier needs this field");
        CommitmentTier item = CommitmentTiers.newCommitmentTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
