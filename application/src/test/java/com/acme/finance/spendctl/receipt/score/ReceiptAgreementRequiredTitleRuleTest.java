package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptAgreementRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ReceiptAgreementRequiredTitleRule rule = new ReceiptAgreementRequiredTitleRule("receipt agreement needs an entry");
        ReceiptAgreement item = ReceiptAgreements.newReceiptAgreement("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
