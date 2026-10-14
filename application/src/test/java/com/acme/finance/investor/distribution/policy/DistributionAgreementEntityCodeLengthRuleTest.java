package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionAgreementEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        DistributionAgreementEntityCodeLengthRule rule = new DistributionAgreementEntityCodeLengthRule(80);
        DistributionAgreement item = DistributionAgreements.newDistributionAgreement("x", "y");
        item.setEntityCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
