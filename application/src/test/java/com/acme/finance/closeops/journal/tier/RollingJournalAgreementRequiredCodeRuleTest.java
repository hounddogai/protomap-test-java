package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingJournalAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingJournalAgreementRequiredCodeRule rule = new RollingJournalAgreementRequiredCodeRule("rolling journal agreement needs an entry");
        RollingJournalAgreement item = RollingJournalAgreements.newRollingJournalAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
