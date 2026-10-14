package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionAgreementRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DistributionAgreementRequiredLabelRule rule = new DistributionAgreementRequiredLabelRule("distribution agreement needs a value");
        DistributionAgreement item = DistributionAgreements.newDistributionAgreement("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
