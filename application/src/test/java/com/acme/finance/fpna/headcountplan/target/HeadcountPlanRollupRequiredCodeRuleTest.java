package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        HeadcountPlanRollupRequiredCodeRule rule = new HeadcountPlanRollupRequiredCodeRule("headcount plan rollup needs an entry");
        HeadcountPlanRollup item = HeadcountPlanRollups.newHeadcountPlanRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
