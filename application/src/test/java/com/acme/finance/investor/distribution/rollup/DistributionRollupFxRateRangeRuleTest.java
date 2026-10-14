package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionRollupFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        DistributionRollupFxRateRangeRule rule = new DistributionRollupFxRateRangeRule(5.5, 1844.0);
        DistributionRollup item = DistributionRollups.newDistributionRollup("x", "y");
        item.setFxRate(1845.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
