package com.acme.finance.regreport.statutoryreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnDraftLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StatutoryReturnDraftLabelLengthRule rule = new StatutoryReturnDraftLabelLengthRule(120);
        StatutoryReturnDraft item = StatutoryReturnDrafts.newStatutoryReturnDraft("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
