package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedJournalAgreementLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CappedJournalAgreementLabelLengthRule rule = new CappedJournalAgreementLabelLengthRule(1000);
        CappedJournalAgreement item = CappedJournalAgreements.newCappedJournalAgreement("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
