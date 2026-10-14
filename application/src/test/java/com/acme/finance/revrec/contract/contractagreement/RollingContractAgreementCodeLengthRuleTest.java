package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingContractAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RollingContractAgreementCodeLengthRule rule = new RollingContractAgreementCodeLengthRule(1000);
        RollingContractAgreement item = RollingContractAgreements.newRollingContractAgreement("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
