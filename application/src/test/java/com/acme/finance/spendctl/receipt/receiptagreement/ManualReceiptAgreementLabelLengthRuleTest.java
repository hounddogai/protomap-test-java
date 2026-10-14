package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualReceiptAgreementLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ManualReceiptAgreementLabelLengthRule rule = new ManualReceiptAgreementLabelLengthRule(1000);
        ManualReceiptAgreement item = ManualReceiptAgreements.newManualReceiptAgreement("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
