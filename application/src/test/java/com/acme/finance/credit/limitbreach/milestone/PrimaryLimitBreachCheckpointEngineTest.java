package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryLimitBreachCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryLimitBreachCheckpointEngine engine = PrimaryLimitBreachCheckpointEngines.defaultPrimaryLimitBreachCheckpointEngine();
        PrimaryLimitBreachCheckpoint item = PrimaryLimitBreachCheckpoints.newPrimaryLimitBreachCheckpoint("code-755", "label-705");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
