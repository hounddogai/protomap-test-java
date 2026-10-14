package com.acme.finance.closeops.accrual.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualDraftEngine engine = AccrualDraftEngines.defaultAccrualDraftEngine();
        AccrualDraft item = AccrualDrafts.newAccrualDraft("code-256", "title-19");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
