package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnDraftEngine engine = TaxReturnDraftEngines.defaultTaxReturnDraftEngine();
        TaxReturnDraft item = TaxReturnDrafts.newTaxReturnDraft("code-456", "title-79");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
