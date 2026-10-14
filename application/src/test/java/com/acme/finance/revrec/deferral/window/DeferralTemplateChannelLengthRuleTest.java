package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralTemplateChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        DeferralTemplateChannelLengthRule rule = new DeferralTemplateChannelLengthRule(86400);
        DeferralTemplate item = DeferralTemplates.newDeferralTemplate("x", "y");
        item.setChannel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
