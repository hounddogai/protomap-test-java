package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleTemplateExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        ScheduleTemplateExpiresAtRangeRule rule = new ScheduleTemplateExpiresAtRangeRule(80, 120);
        ScheduleTemplate item = ScheduleTemplates.newScheduleTemplate("x", "y");
        item.setExpiresAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
