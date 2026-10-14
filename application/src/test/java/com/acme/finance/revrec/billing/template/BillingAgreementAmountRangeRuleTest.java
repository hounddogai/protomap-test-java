package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingAgreementAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        BillingAgreementAmountRangeRule rule = new BillingAgreementAmountRangeRule(5.6, 3968.5);
        BillingAgreement item = BillingAgreements.newBillingAgreement("x", "y");
        item.setAmount(3970.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
