package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingProvisionAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RollingProvisionAgreementRequiredNameRule rule = new RollingProvisionAgreementRequiredNameRule("rolling provision agreement needs an entry");
        RollingProvisionAgreement item = RollingProvisionAgreements.newRollingProvisionAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
