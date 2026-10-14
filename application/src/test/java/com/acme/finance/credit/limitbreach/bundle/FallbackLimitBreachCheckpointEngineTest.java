package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackLimitBreachCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackLimitBreachCheckpointEngine engine = FallbackLimitBreachCheckpointEngines.defaultFallbackLimitBreachCheckpointEngine(Flags.newRegistry());
        FallbackLimitBreachCheckpoint item = FallbackLimitBreachCheckpoints.newFallbackLimitBreachCheckpoint("code-774", "name-52");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
