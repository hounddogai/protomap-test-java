package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleTemplateMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        ScheduleTemplateMinimumRangeRule rule = new ScheduleTemplateMinimumRangeRule(2.4, 2154.7);
        ScheduleTemplate item = ScheduleTemplates.newScheduleTemplate("x", "y");
        item.setMinimum(2156.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
