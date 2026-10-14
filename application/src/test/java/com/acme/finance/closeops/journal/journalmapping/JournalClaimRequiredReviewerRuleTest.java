package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalClaimRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        JournalClaimRequiredReviewerRule rule = new JournalClaimRequiredReviewerRule("journal claim needs this field");
        JournalClaim item = JournalClaims.newJournalClaim("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
