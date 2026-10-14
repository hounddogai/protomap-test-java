package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralTemplateRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        DeferralTemplateRequiredChannelRule rule = new DeferralTemplateRequiredChannelRule("deferral template needs this field");
        DeferralTemplate item = DeferralTemplates.newDeferralTemplate("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
