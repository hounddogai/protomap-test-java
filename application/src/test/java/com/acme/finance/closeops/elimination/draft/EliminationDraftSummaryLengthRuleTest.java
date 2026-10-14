package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationDraftSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        EliminationDraftSummaryLengthRule rule = new EliminationDraftSummaryLengthRule(120);
        EliminationDraft item = EliminationDrafts.newEliminationDraft("x", "y");
        item.setSummary("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
