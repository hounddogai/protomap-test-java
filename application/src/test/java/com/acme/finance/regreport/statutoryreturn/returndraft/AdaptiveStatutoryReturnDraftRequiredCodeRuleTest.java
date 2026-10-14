package com.acme.finance.regreport.statutoryreturn.returndraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveStatutoryReturnDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveStatutoryReturnDraftRequiredCodeRule rule = new AdaptiveStatutoryReturnDraftRequiredCodeRule("adaptive statutory return draft needs an entry");
        AdaptiveStatutoryReturnDraft item = AdaptiveStatutoryReturnDrafts.newAdaptiveStatutoryReturnDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
