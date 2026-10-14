package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanTierNameLengthRuleTest {
    @Test
    void flagsALongName() {
        HeadcountPlanTierNameLengthRule rule = new HeadcountPlanTierNameLengthRule(3600);
        HeadcountPlanTier item = HeadcountPlanTiers.newHeadcountPlanTier("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
