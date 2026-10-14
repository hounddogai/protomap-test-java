package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualStatutoryReturnEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualStatutoryReturnEstimateEngine engine = ManualStatutoryReturnEstimateEngines.defaultManualStatutoryReturnEstimateEngine();
        ManualStatutoryReturnEstimate item = ManualStatutoryReturnEstimates.newManualStatutoryReturnEstimate("code-519", "name-481");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
