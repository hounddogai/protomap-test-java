package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTemplateOverrideRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PendingTemplateOverrideRequiredTitleRule rule = new PendingTemplateOverrideRequiredTitleRule("pending template override needs this field");
        PendingTemplateOverride item = PendingTemplateOverrides.newPendingTemplateOverride("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
