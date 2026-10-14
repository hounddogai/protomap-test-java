package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingJournalClaimTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PendingJournalClaimTitleLengthRule rule = new PendingJournalClaimTitleLengthRule(64);
        PendingJournalClaim item = PendingJournalClaims.newPendingJournalClaim("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
