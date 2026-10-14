package com.acme.finance.investor.commitment.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentDraftSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        CommitmentDraftSequenceRangeRule rule = new CommitmentDraftSequenceRangeRule(32, 255);
        CommitmentDraft item = CommitmentDrafts.newCommitmentDraft("x", "y");
        item.setSequence(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
