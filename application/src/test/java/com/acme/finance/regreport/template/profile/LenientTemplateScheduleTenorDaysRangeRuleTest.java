package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientTemplateScheduleTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        LenientTemplateScheduleTenorDaysRangeRule rule = new LenientTemplateScheduleTenorDaysRangeRule(64, 86400);
        LenientTemplateSchedule item = LenientTemplateSchedules.newLenientTemplateSchedule("x", "y");
        item.setTenorDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
