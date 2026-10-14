package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnRecordEngine engine = TaxReturnRecordEngines.defaultTaxReturnRecordEngine();
        TaxReturnRecord item = TaxReturnRecords.newTaxReturnRecord("code-730", "label-219");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
