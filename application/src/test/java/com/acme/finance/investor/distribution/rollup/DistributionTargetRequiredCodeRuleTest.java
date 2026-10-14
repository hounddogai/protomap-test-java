package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DistributionTargetRequiredCodeRule rule = new DistributionTargetRequiredCodeRule("distribution target needs an entry");
        DistributionTarget item = DistributionTargets.newDistributionTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
