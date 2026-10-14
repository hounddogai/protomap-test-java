package com.acme.finance.fpna.headcountplan.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanItemTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        HeadcountPlanItemTitleLengthRule rule = new HeadcountPlanItemTitleLengthRule(1000);
        HeadcountPlanItem item = HeadcountPlanItems.newHeadcountPlanItem("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
