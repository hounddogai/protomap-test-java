package com.acme.finance.taxops.taxreturn.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnBaselineEngine engine = TaxReturnBaselineEngines.defaultTaxReturnBaselineEngine();
        TaxReturnBaseline item = TaxReturnBaselines.newTaxReturnBaseline("code-816", "title-634");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
