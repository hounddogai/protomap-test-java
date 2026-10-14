package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingJournalClaimRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PendingJournalClaimRequiredTitleRule rule = new PendingJournalClaimRequiredTitleRule("pending journal claim needs a value");
        PendingJournalClaim item = PendingJournalClaims.newPendingJournalClaim("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
