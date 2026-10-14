package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationDraftLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        EliminationDraftLocaleLengthRule rule = new EliminationDraftLocaleLengthRule(3600);
        EliminationDraft item = EliminationDrafts.newEliminationDraft("x", "y");
        item.setLocale("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
