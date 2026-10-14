package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanSlotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        HeadcountPlanSlotTitleLengthRule rule = new HeadcountPlanSlotTitleLengthRule(255);
        HeadcountPlanSlot item = HeadcountPlanSlots.newHeadcountPlanSlot("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
