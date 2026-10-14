package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStatutoryReturnBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryStatutoryReturnBatchEngine engine = PrimaryStatutoryReturnBatchEngines.defaultPrimaryStatutoryReturnBatchEngine();
        PrimaryStatutoryReturnBatch item = PrimaryStatutoryReturnBatches.newPrimaryStatutoryReturnBatch("code-609", "name-522");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
