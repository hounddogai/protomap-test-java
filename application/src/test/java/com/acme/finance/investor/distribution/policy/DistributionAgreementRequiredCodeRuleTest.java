package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DistributionAgreementRequiredCodeRule rule = new DistributionAgreementRequiredCodeRule("distribution agreement needs a value");
        DistributionAgreement item = DistributionAgreements.newDistributionAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
