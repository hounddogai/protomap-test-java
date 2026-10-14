package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanGroupExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        HeadcountPlanGroupExposureRangeRule rule = new HeadcountPlanGroupExposureRangeRule(3.1, 3879.4);
        HeadcountPlanGroup item = HeadcountPlanGroups.newHeadcountPlanGroup("x", "y");
        item.setExposure(3880.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
