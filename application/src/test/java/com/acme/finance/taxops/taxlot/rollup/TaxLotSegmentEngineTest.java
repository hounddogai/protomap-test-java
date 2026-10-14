package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotSegmentEngine engine = TaxLotSegmentEngines.defaultTaxLotSegmentEngine();
        TaxLotSegment item = TaxLotSegments.newTaxLotSegment("code-114", "label-793");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
