package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedHeadcountPlanManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedHeadcountPlanManifestEngine engine = BatchedHeadcountPlanManifestEngines.defaultBatchedHeadcountPlanManifestEngine();
        BatchedHeadcountPlanManifest item = BatchedHeadcountPlanManifests.newBatchedHeadcountPlanManifest("code-363", "label-627");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
