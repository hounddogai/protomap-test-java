package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionVarianceGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        DistributionVarianceGlAccountLengthRule rule = new DistributionVarianceGlAccountLengthRule(86400);
        DistributionVariance item = DistributionVariances.newDistributionVariance("x", "y");
        item.setGlAccount("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
