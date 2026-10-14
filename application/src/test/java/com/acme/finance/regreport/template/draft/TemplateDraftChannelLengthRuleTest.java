package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateDraftChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        TemplateDraftChannelLengthRule rule = new TemplateDraftChannelLengthRule(120);
        TemplateDraft item = TemplateDrafts.newTemplateDraft("x", "y");
        item.setChannel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
