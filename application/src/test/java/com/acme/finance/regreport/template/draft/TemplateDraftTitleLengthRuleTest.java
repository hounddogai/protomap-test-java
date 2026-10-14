package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateDraftTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TemplateDraftTitleLengthRule rule = new TemplateDraftTitleLengthRule(120);
        TemplateDraft item = TemplateDrafts.newTemplateDraft("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
