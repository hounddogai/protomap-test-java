package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanMappingExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        HeadcountPlanMappingExposureRangeRule rule = new HeadcountPlanMappingExposureRangeRule(2.9, 3037.3);
        HeadcountPlanMapping item = HeadcountPlanMappings.newHeadcountPlanMapping("x", "y");
        item.setExposure(3038.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
