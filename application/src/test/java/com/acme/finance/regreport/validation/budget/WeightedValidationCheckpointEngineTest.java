package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedValidationCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedValidationCheckpointEngine engine = WeightedValidationCheckpointEngines.defaultWeightedValidationCheckpointEngine();
        WeightedValidationCheckpoint item = WeightedValidationCheckpoints.newWeightedValidationCheckpoint("code-557", "title-495");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
