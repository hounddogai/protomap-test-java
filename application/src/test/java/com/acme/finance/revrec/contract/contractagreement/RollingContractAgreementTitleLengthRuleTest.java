package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingContractAgreementTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RollingContractAgreementTitleLengthRule rule = new RollingContractAgreementTitleLengthRule(1000);
        RollingContractAgreement item = RollingContractAgreements.newRollingContractAgreement("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
