package com.acme.finance.closeops.consolidation.consolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationDraftRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        PrimaryConsolidationDraftRequiredReviewerRule rule = new PrimaryConsolidationDraftRequiredReviewerRule("primary consolidation draft needs this field");
        PrimaryConsolidationDraft item = PrimaryConsolidationDrafts.newPrimaryConsolidationDraft("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
