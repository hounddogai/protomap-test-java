package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanMappingRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        HeadcountPlanMappingRequiredNameRule rule = new HeadcountPlanMappingRequiredNameRule("headcount plan mapping needs a value");
        HeadcountPlanMapping item = HeadcountPlanMappings.newHeadcountPlanMapping("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
