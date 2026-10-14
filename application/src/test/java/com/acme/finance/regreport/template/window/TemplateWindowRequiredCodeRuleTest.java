package com.acme.finance.regreport.template.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplateWindowRequiredCodeRule rule = new TemplateWindowRequiredCodeRule("template window needs a value");
        TemplateWindow item = TemplateWindows.newTemplateWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
