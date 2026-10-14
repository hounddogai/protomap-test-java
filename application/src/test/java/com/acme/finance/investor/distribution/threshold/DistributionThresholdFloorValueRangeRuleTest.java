package com.acme.finance.investor.distribution.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionThresholdFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        DistributionThresholdFloorValueRangeRule rule = new DistributionThresholdFloorValueRangeRule(8.4, 4505.5);
        DistributionThreshold item = DistributionThresholds.newDistributionThreshold("x", "y");
        item.setFloorValue(4507.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
