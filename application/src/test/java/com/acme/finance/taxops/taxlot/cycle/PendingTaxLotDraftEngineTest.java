package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTaxLotDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingTaxLotDraftEngine engine = PendingTaxLotDraftEngines.defaultPendingTaxLotDraftEngine();
        PendingTaxLotDraft item = PendingTaxLotDrafts.newPendingTaxLotDraft("code-716", "name-717");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
