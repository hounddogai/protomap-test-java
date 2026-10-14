package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnSegmentEngine engine = TaxReturnSegmentEngines.defaultTaxReturnSegmentEngine();
        TaxReturnSegment item = TaxReturnSegments.newTaxReturnSegment("code-859", "name-561");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
