package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanTierRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        RegionalHeadcountPlanTierRequiredContactEmailRule rule = new RegionalHeadcountPlanTierRequiredContactEmailRule("regional headcount plan tier needs a value");
        RegionalHeadcountPlanTier item = RegionalHeadcountPlanTiers.newRegionalHeadcountPlanTier("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
