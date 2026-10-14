package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualReceiptAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualReceiptAgreementRequiredCodeRule rule = new ManualReceiptAgreementRequiredCodeRule("manual receipt agreement needs a value");
        ManualReceiptAgreement item = ManualReceiptAgreements.newManualReceiptAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
