package com.acme.finance.regreport.statutoryreturn.returndraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveStatutoryReturnDraftRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AdaptiveStatutoryReturnDraftRequiredLabelRule rule = new AdaptiveStatutoryReturnDraftRequiredLabelRule("adaptive statutory return draft needs a value");
        AdaptiveStatutoryReturnDraft item = AdaptiveStatutoryReturnDrafts.newAdaptiveStatutoryReturnDraft("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
