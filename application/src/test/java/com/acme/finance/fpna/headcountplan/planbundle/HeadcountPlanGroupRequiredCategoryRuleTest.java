package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanGroupRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        HeadcountPlanGroupRequiredCategoryRule rule = new HeadcountPlanGroupRequiredCategoryRule("headcount plan group needs a value");
        HeadcountPlanGroup item = HeadcountPlanGroups.newHeadcountPlanGroup("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
