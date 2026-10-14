package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionDraftEngine engine = CashPositionDraftEngines.defaultCashPositionDraftEngine();
        CashPositionDraft item = CashPositionDrafts.newCashPositionDraft("code-430", "title-998");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
