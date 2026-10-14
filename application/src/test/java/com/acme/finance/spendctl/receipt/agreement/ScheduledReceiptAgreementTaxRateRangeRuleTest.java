package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledReceiptAgreementTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ScheduledReceiptAgreementTaxRateRangeRule rule = new ScheduledReceiptAgreementTaxRateRangeRule(7.2, 3756.0);
        ScheduledReceiptAgreement item = ScheduledReceiptAgreements.newScheduledReceiptAgreement("x", "y");
        item.setTaxRate(3757.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
