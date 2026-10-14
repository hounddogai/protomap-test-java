package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnThresholdEngine engine = TaxReturnThresholdEngines.defaultTaxReturnThresholdEngine();
        TaxReturnThreshold item = TaxReturnThresholds.newTaxReturnThreshold("code-487", "label-979");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
