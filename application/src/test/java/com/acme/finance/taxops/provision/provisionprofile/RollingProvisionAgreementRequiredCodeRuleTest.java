package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingProvisionAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingProvisionAgreementRequiredCodeRule rule = new RollingProvisionAgreementRequiredCodeRule("rolling provision agreement needs a value");
        RollingProvisionAgreement item = RollingProvisionAgreements.newRollingProvisionAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
