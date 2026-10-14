package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ProvisionAgreementRequiredNameRule rule = new ProvisionAgreementRequiredNameRule("provision agreement needs a value");
        ProvisionAgreement item = ProvisionAgreements.newProvisionAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
