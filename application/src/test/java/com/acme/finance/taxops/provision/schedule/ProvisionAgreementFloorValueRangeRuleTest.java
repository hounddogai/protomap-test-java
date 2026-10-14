package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionAgreementFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        ProvisionAgreementFloorValueRangeRule rule = new ProvisionAgreementFloorValueRangeRule(7.9, 327.0);
        ProvisionAgreement item = ProvisionAgreements.newProvisionAgreement("x", "y");
        item.setFloorValue(328.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
