package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateOverrideLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TemplateOverrideLabelLengthRule rule = new TemplateOverrideLabelLengthRule(1000);
        TemplateOverride item = TemplateOverrides.newTemplateOverride("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
