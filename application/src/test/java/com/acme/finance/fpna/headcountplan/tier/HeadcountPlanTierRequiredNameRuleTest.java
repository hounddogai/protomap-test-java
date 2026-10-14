package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanTierRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        HeadcountPlanTierRequiredNameRule rule = new HeadcountPlanTierRequiredNameRule("headcount plan tier needs a value");
        HeadcountPlanTier item = HeadcountPlanTiers.newHeadcountPlanTier("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
