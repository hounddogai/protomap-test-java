package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationManifestEngine engine = AllocationManifestEngines.defaultAllocationManifestEngine();
        AllocationManifest item = AllocationManifests.newAllocationManifest("code-538", "name-983");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
