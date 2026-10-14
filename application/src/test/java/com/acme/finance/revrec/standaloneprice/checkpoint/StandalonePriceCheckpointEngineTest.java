package com.acme.finance.revrec.standaloneprice.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceCheckpointEngine engine = StandalonePriceCheckpointEngines.defaultStandalonePriceCheckpointEngine();
        StandalonePriceCheckpoint item = StandalonePriceCheckpoints.newStandalonePriceCheckpoint("code-388", "name-582");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
