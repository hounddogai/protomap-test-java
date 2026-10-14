package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedJournalAgreementFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        CappedJournalAgreementFxRateRangeRule rule = new CappedJournalAgreementFxRateRangeRule(8.9, 2733.8);
        CappedJournalAgreement item = CappedJournalAgreements.newCappedJournalAgreement("x", "y");
        item.setFxRate(2735.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
