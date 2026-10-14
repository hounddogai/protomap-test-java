package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalAgreementMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        RenewalAgreementMaximumRangeRule rule = new RenewalAgreementMaximumRangeRule(5.3, 1561.9);
        RenewalAgreement item = RenewalAgreements.newRenewalAgreement("x", "y");
        item.setMaximum(1563.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
