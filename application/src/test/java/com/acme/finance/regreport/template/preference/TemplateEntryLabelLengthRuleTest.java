package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateEntryLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TemplateEntryLabelLengthRule rule = new TemplateEntryLabelLengthRule(32);
        TemplateEntry item = TemplateEntries.newTemplateEntry("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
