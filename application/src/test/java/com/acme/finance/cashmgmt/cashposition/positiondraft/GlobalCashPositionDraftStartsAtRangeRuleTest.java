package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCashPositionDraftStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        GlobalCashPositionDraftStartsAtRangeRule rule = new GlobalCashPositionDraftStartsAtRangeRule(120, 3600);
        GlobalCashPositionDraft item = GlobalCashPositionDrafts.newGlobalCashPositionDraft("x", "y");
        item.setStartsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
