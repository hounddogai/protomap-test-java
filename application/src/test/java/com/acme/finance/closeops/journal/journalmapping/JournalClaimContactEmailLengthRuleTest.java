package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalClaimContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        JournalClaimContactEmailLengthRule rule = new JournalClaimContactEmailLengthRule(120);
        JournalClaim item = JournalClaims.newJournalClaim("x", "y");
        item.setContactEmail("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
