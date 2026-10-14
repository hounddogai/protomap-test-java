package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingContractAgreementDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        RollingContractAgreementDescriptionLengthRule rule = new RollingContractAgreementDescriptionLengthRule(1000);
        RollingContractAgreement item = RollingContractAgreements.newRollingContractAgreement("x", "y");
        item.setDescription("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
