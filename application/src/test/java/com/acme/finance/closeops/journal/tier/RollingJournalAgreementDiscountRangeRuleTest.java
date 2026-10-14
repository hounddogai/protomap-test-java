package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingJournalAgreementDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        RollingJournalAgreementDiscountRangeRule rule = new RollingJournalAgreementDiscountRangeRule(3.2, 2097.8);
        RollingJournalAgreement item = RollingJournalAgreements.newRollingJournalAgreement("x", "y");
        item.setDiscount(2099.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
