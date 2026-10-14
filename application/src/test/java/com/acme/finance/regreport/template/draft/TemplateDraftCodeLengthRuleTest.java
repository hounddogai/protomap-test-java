package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TemplateDraftCodeLengthRule rule = new TemplateDraftCodeLengthRule(16);
        TemplateDraft item = TemplateDrafts.newTemplateDraft("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
