package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientTemplateScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientTemplateScheduleCodeLengthRule rule = new LenientTemplateScheduleCodeLengthRule(32);
        LenientTemplateSchedule item = LenientTemplateSchedules.newLenientTemplateSchedule("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
