package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionRollupSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        DistributionRollupSequenceRangeRule rule = new DistributionRollupSequenceRangeRule(32, 1000);
        DistributionRollup item = DistributionRollups.newDistributionRollup("x", "y");
        item.setSequence(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
