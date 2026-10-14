package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DistributionRollupRequiredCodeRule rule = new DistributionRollupRequiredCodeRule("distribution rollup needs this field");
        DistributionRollup item = DistributionRollups.newDistributionRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
