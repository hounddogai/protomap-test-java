package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingJournalClaimTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RollingJournalClaimTitleLengthRule rule = new RollingJournalClaimTitleLengthRule(120);
        RollingJournalClaim item = RollingJournalClaims.newRollingJournalClaim("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
