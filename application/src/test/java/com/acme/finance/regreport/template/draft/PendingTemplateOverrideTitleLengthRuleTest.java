package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTemplateOverrideTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PendingTemplateOverrideTitleLengthRule rule = new PendingTemplateOverrideTitleLengthRule(86400);
        PendingTemplateOverride item = PendingTemplateOverrides.newPendingTemplateOverride("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
