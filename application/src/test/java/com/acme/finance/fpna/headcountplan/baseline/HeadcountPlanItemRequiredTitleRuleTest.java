package com.acme.finance.fpna.headcountplan.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanItemRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        HeadcountPlanItemRequiredTitleRule rule = new HeadcountPlanItemRequiredTitleRule("headcount plan item needs an entry");
        HeadcountPlanItem item = HeadcountPlanItems.newHeadcountPlanItem("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
