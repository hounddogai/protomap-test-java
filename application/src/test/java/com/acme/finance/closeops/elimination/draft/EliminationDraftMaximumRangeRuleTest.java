package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationDraftMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        EliminationDraftMaximumRangeRule rule = new EliminationDraftMaximumRangeRule(2.7, 2452.0);
        EliminationDraft item = EliminationDrafts.newEliminationDraft("x", "y");
        item.setMaximum(2453.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
