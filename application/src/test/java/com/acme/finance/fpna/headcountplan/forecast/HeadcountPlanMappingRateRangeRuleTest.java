package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanMappingRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        HeadcountPlanMappingRateRangeRule rule = new HeadcountPlanMappingRateRangeRule(4.7, 1216.9);
        HeadcountPlanMapping item = HeadcountPlanMappings.newHeadcountPlanMapping("x", "y");
        item.setRate(1218.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
