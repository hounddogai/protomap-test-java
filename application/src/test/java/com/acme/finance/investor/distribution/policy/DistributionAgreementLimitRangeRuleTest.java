package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionAgreementLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        DistributionAgreementLimitRangeRule rule = new DistributionAgreementLimitRangeRule(64, 1000);
        DistributionAgreement item = DistributionAgreements.newDistributionAgreement("x", "y");
        item.setLimit(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
