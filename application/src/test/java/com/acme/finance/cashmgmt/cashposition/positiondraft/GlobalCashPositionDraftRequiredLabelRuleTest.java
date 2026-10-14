package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCashPositionDraftRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalCashPositionDraftRequiredLabelRule rule = new GlobalCashPositionDraftRequiredLabelRule("global cash position draft needs a value");
        GlobalCashPositionDraft item = GlobalCashPositionDrafts.newGlobalCashPositionDraft("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
