package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingJournalClaimEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        PendingJournalClaimEndsAtRangeRule rule = new PendingJournalClaimEndsAtRangeRule(16, 255);
        PendingJournalClaim item = PendingJournalClaims.newPendingJournalClaim("x", "y");
        item.setEndsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
