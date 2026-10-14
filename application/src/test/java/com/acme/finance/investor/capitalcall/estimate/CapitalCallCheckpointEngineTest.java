package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CapitalCallCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallCheckpointEngine engine = CapitalCallCheckpointEngines.defaultCapitalCallCheckpointEngine(Flags.newRegistry());
        CapitalCallCheckpoint item = CapitalCallCheckpoints.newCapitalCallCheckpoint("code-437", "label-207");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
