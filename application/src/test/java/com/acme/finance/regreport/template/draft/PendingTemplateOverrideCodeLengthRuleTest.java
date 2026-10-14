package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTemplateOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingTemplateOverrideCodeLengthRule rule = new PendingTemplateOverrideCodeLengthRule(32);
        PendingTemplateOverride item = PendingTemplateOverrides.newPendingTemplateOverride("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
