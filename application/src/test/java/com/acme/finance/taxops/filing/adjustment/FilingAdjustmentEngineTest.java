package com.acme.finance.taxops.filing.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingAdjustmentEngine engine = FilingAdjustmentEngines.defaultFilingAdjustmentEngine();
        FilingAdjustment item = FilingAdjustments.newFilingAdjustment("code-4", "name-69");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
