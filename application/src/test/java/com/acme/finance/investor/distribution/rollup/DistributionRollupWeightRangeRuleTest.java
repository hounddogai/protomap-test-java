package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionRollupWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        DistributionRollupWeightRangeRule rule = new DistributionRollupWeightRangeRule(3.6, 3972.4);
        DistributionRollup item = DistributionRollups.newDistributionRollup("x", "y");
        item.setWeight(3973.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
