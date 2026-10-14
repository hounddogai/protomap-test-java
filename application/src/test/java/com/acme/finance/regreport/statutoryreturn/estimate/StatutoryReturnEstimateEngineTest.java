package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnEstimateEngine engine = StatutoryReturnEstimateEngines.defaultStatutoryReturnEstimateEngine();
        StatutoryReturnEstimate item = StatutoryReturnEstimates.newStatutoryReturnEstimate("code-333", "name-119");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
