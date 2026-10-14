package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedJournalAgreementRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        CappedJournalAgreementRequiredSummaryRule rule = new CappedJournalAgreementRequiredSummaryRule("capped journal agreement needs this field");
        CappedJournalAgreement item = CappedJournalAgreements.newCappedJournalAgreement("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
