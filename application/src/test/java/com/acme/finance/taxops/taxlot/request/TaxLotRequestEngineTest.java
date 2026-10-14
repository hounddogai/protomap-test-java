package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotRequestEngine engine = TaxLotRequestEngines.defaultTaxLotRequestEngine();
        TaxLotRequest item = TaxLotRequests.newTaxLotRequest("code-666", "name-816");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
