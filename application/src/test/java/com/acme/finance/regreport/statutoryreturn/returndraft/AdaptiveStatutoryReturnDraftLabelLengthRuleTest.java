package com.acme.finance.regreport.statutoryreturn.returndraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveStatutoryReturnDraftLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AdaptiveStatutoryReturnDraftLabelLengthRule rule = new AdaptiveStatutoryReturnDraftLabelLengthRule(80);
        AdaptiveStatutoryReturnDraft item = AdaptiveStatutoryReturnDrafts.newAdaptiveStatutoryReturnDraft("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
