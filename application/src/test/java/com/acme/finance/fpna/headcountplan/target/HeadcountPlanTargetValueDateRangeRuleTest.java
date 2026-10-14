package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanTargetValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        HeadcountPlanTargetValueDateRangeRule rule = new HeadcountPlanTargetValueDateRangeRule(64, 80);
        HeadcountPlanTarget item = HeadcountPlanTargets.newHeadcountPlanTarget("x", "y");
        item.setValueDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
