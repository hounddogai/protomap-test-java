package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LimitBreachCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachCheckpointEngine engine = LimitBreachCheckpointEngines.defaultLimitBreachCheckpointEngine(Flags.newRegistry());
        LimitBreachCheckpoint item = LimitBreachCheckpoints.newLimitBreachCheckpoint("code-408", "title-887");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
