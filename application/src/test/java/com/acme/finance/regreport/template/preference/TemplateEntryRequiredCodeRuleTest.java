package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateEntryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplateEntryRequiredCodeRule rule = new TemplateEntryRequiredCodeRule("template entry needs a value");
        TemplateEntry item = TemplateEntries.newTemplateEntry("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
