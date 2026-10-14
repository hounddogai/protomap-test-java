package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptAgreementRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        ReceiptAgreementRequiredRegionRule rule = new ReceiptAgreementRequiredRegionRule("receipt agreement needs an entry");
        ReceiptAgreement item = ReceiptAgreements.newReceiptAgreement("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
