package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictJournalClaimRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        StrictJournalClaimRequiredNameRule rule = new StrictJournalClaimRequiredNameRule("strict journal claim needs an entry");
        StrictJournalClaim item = StrictJournalClaims.newStrictJournalClaim("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
