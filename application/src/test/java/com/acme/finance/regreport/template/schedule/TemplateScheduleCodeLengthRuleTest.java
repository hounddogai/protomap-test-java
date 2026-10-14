package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateScheduleCodeLengthRule rule = new TemplateScheduleCodeLengthRule(3600);
        TemplateSchedule item = TemplateSchedules.newTemplateSchedule("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
