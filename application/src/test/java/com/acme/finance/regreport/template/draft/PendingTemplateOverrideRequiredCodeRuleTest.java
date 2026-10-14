package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTemplateOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingTemplateOverrideRequiredCodeRule rule = new PendingTemplateOverrideRequiredCodeRule("pending template override needs this field");
        PendingTemplateOverride item = PendingTemplateOverrides.newPendingTemplateOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
