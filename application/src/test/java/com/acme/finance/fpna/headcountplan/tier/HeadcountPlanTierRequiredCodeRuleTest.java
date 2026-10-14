package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        HeadcountPlanTierRequiredCodeRule rule = new HeadcountPlanTierRequiredCodeRule("headcount plan tier needs this field");
        HeadcountPlanTier item = HeadcountPlanTiers.newHeadcountPlanTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
