package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingProvisionAgreementTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        RollingProvisionAgreementTimezoneLengthRule rule = new RollingProvisionAgreementTimezoneLengthRule(16);
        RollingProvisionAgreement item = RollingProvisionAgreements.newRollingProvisionAgreement("x", "y");
        item.setTimezone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
