package com.acme.finance.regreport.statutoryreturn.returndraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveStatutoryReturnDraftPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        AdaptiveStatutoryReturnDraftPhoneLengthRule rule = new AdaptiveStatutoryReturnDraftPhoneLengthRule(32);
        AdaptiveStatutoryReturnDraft item = AdaptiveStatutoryReturnDrafts.newAdaptiveStatutoryReturnDraft("x", "y");
        item.setPhone("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
