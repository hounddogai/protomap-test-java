package com.acme.finance.regreport.template.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateWindowLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TemplateWindowLabelLengthRule rule = new TemplateWindowLabelLengthRule(255);
        TemplateWindow item = TemplateWindows.newTemplateWindow("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
