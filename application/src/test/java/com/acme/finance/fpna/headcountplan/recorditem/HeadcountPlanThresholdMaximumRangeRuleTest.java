package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanThresholdMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        HeadcountPlanThresholdMaximumRangeRule rule = new HeadcountPlanThresholdMaximumRangeRule(2.4, 1526.2);
        HeadcountPlanThreshold item = HeadcountPlanThresholds.newHeadcountPlanThreshold("x", "y");
        item.setMaximum(1527.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
