package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionBundleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DistributionBundleRequiredNameRule rule = new DistributionBundleRequiredNameRule("distribution bundle needs an entry");
        DistributionBundle item = DistributionBundles.newDistributionBundle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
