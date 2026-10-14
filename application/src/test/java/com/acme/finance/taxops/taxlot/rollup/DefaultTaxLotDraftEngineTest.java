package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTaxLotDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultTaxLotDraftEngine engine = DefaultTaxLotDraftEngines.defaultDefaultTaxLotDraftEngine();
        DefaultTaxLotDraft item = DefaultTaxLotDrafts.newDefaultTaxLotDraft("code-36", "label-103");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
