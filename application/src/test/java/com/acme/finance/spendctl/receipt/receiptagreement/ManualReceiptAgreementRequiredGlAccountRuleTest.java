package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualReceiptAgreementRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        ManualReceiptAgreementRequiredGlAccountRule rule = new ManualReceiptAgreementRequiredGlAccountRule("manual receipt agreement needs an entry");
        ManualReceiptAgreement item = ManualReceiptAgreements.newManualReceiptAgreement("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
