package com.acme.finance.regreport.statutoryreturn.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnDraftCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        StatutoryReturnDraftCeilingRangeRule rule = new StatutoryReturnDraftCeilingRangeRule(5.1, 3373.1);
        StatutoryReturnDraft item = StatutoryReturnDrafts.newStatutoryReturnDraft("x", "y");
        item.setCeiling(3374.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
