package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanGroupCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        HeadcountPlanGroupCategoryLengthRule rule = new HeadcountPlanGroupCategoryLengthRule(16);
        HeadcountPlanGroup item = HeadcountPlanGroups.newHeadcountPlanGroup("x", "y");
        item.setCategory("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
