package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingAgreementCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        BillingAgreementCeilingRangeRule rule = new BillingAgreementCeilingRangeRule(5.6, 2046.1);
        BillingAgreement item = BillingAgreements.newBillingAgreement("x", "y");
        item.setCeiling(2047.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
