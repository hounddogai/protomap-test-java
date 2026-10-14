package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ProvisionAgreementRequiredCodeRule rule = new ProvisionAgreementRequiredCodeRule("provision agreement needs an entry");
        ProvisionAgreement item = ProvisionAgreements.newProvisionAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
