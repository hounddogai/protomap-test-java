package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualReceiptAgreementRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ManualReceiptAgreementRequiredTitleRule rule = new ManualReceiptAgreementRequiredTitleRule("manual receipt agreement needs this field");
        ManualReceiptAgreement item = ManualReceiptAgreements.newManualReceiptAgreement("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
