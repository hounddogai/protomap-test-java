package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingJournalAgreementRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        RollingJournalAgreementRequiredContactEmailRule rule = new RollingJournalAgreementRequiredContactEmailRule("rolling journal agreement needs an entry");
        RollingJournalAgreement item = RollingJournalAgreements.newRollingJournalAgreement("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
