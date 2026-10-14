package com.acme.finance.regreport.statutoryreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StatutoryReturnDraftRequiredCodeRule rule = new StatutoryReturnDraftRequiredCodeRule("statutory return draft needs an entry");
        StatutoryReturnDraft item = StatutoryReturnDrafts.newStatutoryReturnDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
