package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingJournalAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingJournalAgreementCodeLengthRule rule = new RollingJournalAgreementCodeLengthRule(120);
        RollingJournalAgreement item = RollingJournalAgreements.newRollingJournalAgreement("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
