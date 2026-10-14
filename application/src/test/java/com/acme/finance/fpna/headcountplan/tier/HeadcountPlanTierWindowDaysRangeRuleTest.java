package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanTierWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        HeadcountPlanTierWindowDaysRangeRule rule = new HeadcountPlanTierWindowDaysRangeRule(32, 64);
        HeadcountPlanTier item = HeadcountPlanTiers.newHeadcountPlanTier("x", "y");
        item.setWindowDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
