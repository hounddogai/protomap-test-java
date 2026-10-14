package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingJournalAgreementRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        RollingJournalAgreementRequiredOwnerIdRule rule = new RollingJournalAgreementRequiredOwnerIdRule("rolling journal agreement needs an entry");
        RollingJournalAgreement item = RollingJournalAgreements.newRollingJournalAgreement("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
