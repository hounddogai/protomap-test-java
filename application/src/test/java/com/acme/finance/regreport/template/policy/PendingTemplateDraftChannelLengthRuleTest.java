package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTemplateDraftChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        PendingTemplateDraftChannelLengthRule rule = new PendingTemplateDraftChannelLengthRule(32);
        PendingTemplateDraft item = PendingTemplateDrafts.newPendingTemplateDraft("x", "y");
        item.setChannel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
