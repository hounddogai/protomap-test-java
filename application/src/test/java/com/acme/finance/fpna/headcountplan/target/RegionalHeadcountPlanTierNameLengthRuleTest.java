package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanTierNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RegionalHeadcountPlanTierNameLengthRule rule = new RegionalHeadcountPlanTierNameLengthRule(1000);
        RegionalHeadcountPlanTier item = RegionalHeadcountPlanTiers.newRegionalHeadcountPlanTier("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
