package com.acme.finance.fpna.headcountplan.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanSlotBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        HeadcountPlanSlotBookingDateRangeRule rule = new HeadcountPlanSlotBookingDateRangeRule(16, 32);
        HeadcountPlanSlot item = HeadcountPlanSlots.newHeadcountPlanSlot("x", "y");
        item.setBookingDate(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
