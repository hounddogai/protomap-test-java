package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DistributionBundleRequiredCodeRule rule = new DistributionBundleRequiredCodeRule("distribution bundle needs a value");
        DistributionBundle item = DistributionBundles.newDistributionBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
