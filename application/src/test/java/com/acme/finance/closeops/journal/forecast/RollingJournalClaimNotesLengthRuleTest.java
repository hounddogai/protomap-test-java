package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingJournalClaimNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        RollingJournalClaimNotesLengthRule rule = new RollingJournalClaimNotesLengthRule(255);
        RollingJournalClaim item = RollingJournalClaims.newRollingJournalClaim("x", "y");
        item.setNotes("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
