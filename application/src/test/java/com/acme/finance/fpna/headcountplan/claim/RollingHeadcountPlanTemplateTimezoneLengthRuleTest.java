package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingHeadcountPlanTemplateTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        RollingHeadcountPlanTemplateTimezoneLengthRule rule = new RollingHeadcountPlanTemplateTimezoneLengthRule(32);
        RollingHeadcountPlanTemplate item = RollingHeadcountPlanTemplates.newRollingHeadcountPlanTemplate("x", "y");
        item.setTimezone("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
