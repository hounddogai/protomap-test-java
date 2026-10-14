package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingHeadcountPlanTemplateBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        RollingHeadcountPlanTemplateBookingDateRangeRule rule = new RollingHeadcountPlanTemplateBookingDateRangeRule(32, 1000);
        RollingHeadcountPlanTemplate item = RollingHeadcountPlanTemplates.newRollingHeadcountPlanTemplate("x", "y");
        item.setBookingDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
