package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalAgreementRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        RenewalAgreementRetriesRangeRule rule = new RenewalAgreementRetriesRangeRule(255, 3600);
        RenewalAgreement item = RenewalAgreements.newRenewalAgreement("x", "y");
        item.setRetries(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
