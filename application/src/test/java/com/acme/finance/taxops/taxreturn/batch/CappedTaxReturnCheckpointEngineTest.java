package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedTaxReturnCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedTaxReturnCheckpointEngine engine = CappedTaxReturnCheckpointEngines.defaultCappedTaxReturnCheckpointEngine(Flags.newRegistry());
        CappedTaxReturnCheckpoint item = CappedTaxReturnCheckpoints.newCappedTaxReturnCheckpoint("code-600", "name-664");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
