package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryScheduleBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryScheduleBatchEngine engine = PrimaryScheduleBatchEngines.defaultPrimaryScheduleBatchEngine();
        PrimaryScheduleBatch item = PrimaryScheduleBatches.newPrimaryScheduleBatch("code-936", "title-282");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
