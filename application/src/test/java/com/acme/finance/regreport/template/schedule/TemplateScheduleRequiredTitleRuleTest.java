package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateScheduleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TemplateScheduleRequiredTitleRule rule = new TemplateScheduleRequiredTitleRule("template schedule needs an entry");
        TemplateSchedule item = TemplateSchedules.newTemplateSchedule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
