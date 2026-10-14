package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralTemplateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        DeferralTemplateNameLengthRule rule = new DeferralTemplateNameLengthRule(255);
        DeferralTemplate item = DeferralTemplates.newDeferralTemplate("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
