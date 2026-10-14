package com.acme.finance.investor.commitment.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentDraftFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        CommitmentDraftFxRateRangeRule rule = new CommitmentDraftFxRateRangeRule(8.6, 2403.5);
        CommitmentDraft item = CommitmentDrafts.newCommitmentDraft("x", "y");
        item.setFxRate(2405.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
