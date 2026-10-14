package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedJournalAgreementGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        CappedJournalAgreementGraceDaysRangeRule rule = new CappedJournalAgreementGraceDaysRangeRule(16, 3600);
        CappedJournalAgreement item = CappedJournalAgreements.newCappedJournalAgreement("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
