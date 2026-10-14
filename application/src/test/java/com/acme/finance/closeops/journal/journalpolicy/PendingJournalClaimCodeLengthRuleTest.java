package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingJournalClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingJournalClaimCodeLengthRule rule = new PendingJournalClaimCodeLengthRule(3600);
        PendingJournalClaim item = PendingJournalClaims.newPendingJournalClaim("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
