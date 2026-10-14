package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptAgreementTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ReceiptAgreementTaxRateRangeRule rule = new ReceiptAgreementTaxRateRangeRule(7.3, 4570.8);
        ReceiptAgreement item = ReceiptAgreements.newReceiptAgreement("x", "y");
        item.setTaxRate(4572.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
