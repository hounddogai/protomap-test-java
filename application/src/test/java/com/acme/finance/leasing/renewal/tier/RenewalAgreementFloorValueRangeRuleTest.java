package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalAgreementFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        RenewalAgreementFloorValueRangeRule rule = new RenewalAgreementFloorValueRangeRule(2.2, 4613.3);
        RenewalAgreement item = RenewalAgreements.newRenewalAgreement("x", "y");
        item.setFloorValue(4614.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
