package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotDraftEngine engine = TaxLotDraftEngines.defaultTaxLotDraftEngine();
        TaxLotDraft item = TaxLotDrafts.newTaxLotDraft("code-769", "name-912");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
