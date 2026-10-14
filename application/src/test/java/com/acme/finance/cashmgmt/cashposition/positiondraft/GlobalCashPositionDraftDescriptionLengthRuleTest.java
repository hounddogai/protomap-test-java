package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCashPositionDraftDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        GlobalCashPositionDraftDescriptionLengthRule rule = new GlobalCashPositionDraftDescriptionLengthRule(64);
        GlobalCashPositionDraft item = GlobalCashPositionDrafts.newGlobalCashPositionDraft("x", "y");
        item.setDescription("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
