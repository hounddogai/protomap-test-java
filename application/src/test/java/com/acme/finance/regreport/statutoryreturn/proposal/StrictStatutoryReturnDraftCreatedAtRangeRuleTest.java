package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnDraftCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        StrictStatutoryReturnDraftCreatedAtRangeRule rule = new StrictStatutoryReturnDraftCreatedAtRangeRule(16, 1000);
        StrictStatutoryReturnDraft item = StrictStatutoryReturnDrafts.newStrictStatutoryReturnDraft("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
