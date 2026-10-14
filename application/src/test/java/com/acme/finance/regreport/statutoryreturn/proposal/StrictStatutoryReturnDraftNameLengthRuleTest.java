package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnDraftNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StrictStatutoryReturnDraftNameLengthRule rule = new StrictStatutoryReturnDraftNameLengthRule(16);
        StrictStatutoryReturnDraft item = StrictStatutoryReturnDrafts.newStrictStatutoryReturnDraft("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
