package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientTemplateScheduleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LenientTemplateScheduleLabelLengthRule rule = new LenientTemplateScheduleLabelLengthRule(255);
        LenientTemplateSchedule item = LenientTemplateSchedules.newLenientTemplateSchedule("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
