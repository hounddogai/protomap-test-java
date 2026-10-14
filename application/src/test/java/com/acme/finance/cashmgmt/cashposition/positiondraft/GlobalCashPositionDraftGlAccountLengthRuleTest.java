package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCashPositionDraftGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        GlobalCashPositionDraftGlAccountLengthRule rule = new GlobalCashPositionDraftGlAccountLengthRule(3600);
        GlobalCashPositionDraft item = GlobalCashPositionDrafts.newGlobalCashPositionDraft("x", "y");
        item.setGlAccount("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
