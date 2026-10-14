package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantCheckpointEngine engine = CovenantCheckpointEngines.defaultCovenantCheckpointEngine(Flags.newRegistry());
        CovenantCheckpoint item = CovenantCheckpoints.newCovenantCheckpoint("code-979", "name-718");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
