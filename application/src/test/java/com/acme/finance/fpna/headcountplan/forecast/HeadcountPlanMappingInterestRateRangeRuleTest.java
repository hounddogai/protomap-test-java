package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanMappingInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        HeadcountPlanMappingInterestRateRangeRule rule = new HeadcountPlanMappingInterestRateRangeRule(1.5, 2956.2);
        HeadcountPlanMapping item = HeadcountPlanMappings.newHeadcountPlanMapping("x", "y");
        item.setInterestRate(2957.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
