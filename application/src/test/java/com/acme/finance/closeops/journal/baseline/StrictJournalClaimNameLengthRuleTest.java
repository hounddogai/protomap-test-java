package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictJournalClaimNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StrictJournalClaimNameLengthRule rule = new StrictJournalClaimNameLengthRule(64);
        StrictJournalClaim item = StrictJournalClaims.newStrictJournalClaim("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
