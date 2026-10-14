package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingContractAgreementLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RollingContractAgreementLabelLengthRule rule = new RollingContractAgreementLabelLengthRule(120);
        RollingContractAgreement item = RollingContractAgreements.newRollingContractAgreement("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
