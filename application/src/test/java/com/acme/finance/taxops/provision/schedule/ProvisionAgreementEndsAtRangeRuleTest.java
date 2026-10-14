package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionAgreementEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ProvisionAgreementEndsAtRangeRule rule = new ProvisionAgreementEndsAtRangeRule(32, 64);
        ProvisionAgreement item = ProvisionAgreements.newProvisionAgreement("x", "y");
        item.setEndsAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
