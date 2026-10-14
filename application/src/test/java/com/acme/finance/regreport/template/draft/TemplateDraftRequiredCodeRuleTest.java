package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TemplateDraftRequiredCodeRule rule = new TemplateDraftRequiredCodeRule("template draft needs a value");
        TemplateDraft item = TemplateDrafts.newTemplateDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
