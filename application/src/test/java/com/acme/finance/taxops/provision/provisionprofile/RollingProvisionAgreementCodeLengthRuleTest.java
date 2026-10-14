package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingProvisionAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingProvisionAgreementCodeLengthRule rule = new RollingProvisionAgreementCodeLengthRule(80);
        RollingProvisionAgreement item = RollingProvisionAgreements.newRollingProvisionAgreement("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
