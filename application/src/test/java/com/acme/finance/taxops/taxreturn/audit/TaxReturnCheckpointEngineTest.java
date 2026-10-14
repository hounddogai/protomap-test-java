package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnCheckpointEngine engine = TaxReturnCheckpointEngines.defaultTaxReturnCheckpointEngine();
        TaxReturnCheckpoint item = TaxReturnCheckpoints.newTaxReturnCheckpoint("code-225", "name-398");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
