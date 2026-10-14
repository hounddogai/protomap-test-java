package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalHeadcountPlanTierRequiredCodeRule rule = new RegionalHeadcountPlanTierRequiredCodeRule("regional headcount plan tier needs this field");
        RegionalHeadcountPlanTier item = RegionalHeadcountPlanTiers.newRegionalHeadcountPlanTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
