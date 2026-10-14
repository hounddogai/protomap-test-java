package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnCheckpointEngine engine = StatutoryReturnCheckpointEngines.defaultStatutoryReturnCheckpointEngine();
        StatutoryReturnCheckpoint item = StatutoryReturnCheckpoints.newStatutoryReturnCheckpoint("code-277", "name-875");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
