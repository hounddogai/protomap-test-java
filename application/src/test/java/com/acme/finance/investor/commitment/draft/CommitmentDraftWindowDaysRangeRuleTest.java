package com.acme.finance.investor.commitment.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentDraftWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        CommitmentDraftWindowDaysRangeRule rule = new CommitmentDraftWindowDaysRangeRule(80, 255);
        CommitmentDraft item = CommitmentDrafts.newCommitmentDraft("x", "y");
        item.setWindowDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
