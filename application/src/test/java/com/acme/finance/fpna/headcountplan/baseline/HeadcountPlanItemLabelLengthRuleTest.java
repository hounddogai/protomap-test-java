package com.acme.finance.fpna.headcountplan.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanItemLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        HeadcountPlanItemLabelLengthRule rule = new HeadcountPlanItemLabelLengthRule(64);
        HeadcountPlanItem item = HeadcountPlanItems.newHeadcountPlanItem("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
