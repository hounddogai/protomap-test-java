package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTemplateDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingTemplateDraftRequiredCodeRule rule = new PendingTemplateDraftRequiredCodeRule("pending template draft needs a value");
        PendingTemplateDraft item = PendingTemplateDrafts.newPendingTemplateDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
