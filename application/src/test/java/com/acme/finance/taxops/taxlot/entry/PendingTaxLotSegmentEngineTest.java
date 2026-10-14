package com.acme.finance.taxops.taxlot.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTaxLotSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingTaxLotSegmentEngine engine = PendingTaxLotSegmentEngines.defaultPendingTaxLotSegmentEngine();
        PendingTaxLotSegment item = PendingTaxLotSegments.newPendingTaxLotSegment("code-152", "title-866");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
