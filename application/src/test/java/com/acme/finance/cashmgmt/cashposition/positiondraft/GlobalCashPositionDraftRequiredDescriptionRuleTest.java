package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCashPositionDraftRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        GlobalCashPositionDraftRequiredDescriptionRule rule = new GlobalCashPositionDraftRequiredDescriptionRule("global cash position draft needs this field");
        GlobalCashPositionDraft item = GlobalCashPositionDrafts.newGlobalCashPositionDraft("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
