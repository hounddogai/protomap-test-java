package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTemplateDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingTemplateDraftCodeLengthRule rule = new PendingTemplateDraftCodeLengthRule(255);
        PendingTemplateDraft item = PendingTemplateDrafts.newPendingTemplateDraft("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
