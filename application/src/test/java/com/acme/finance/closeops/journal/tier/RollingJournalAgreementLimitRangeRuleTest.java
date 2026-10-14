package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingJournalAgreementLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        RollingJournalAgreementLimitRangeRule rule = new RollingJournalAgreementLimitRangeRule(120, 120);
        RollingJournalAgreement item = RollingJournalAgreements.newRollingJournalAgreement("x", "y");
        item.setLimit(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
