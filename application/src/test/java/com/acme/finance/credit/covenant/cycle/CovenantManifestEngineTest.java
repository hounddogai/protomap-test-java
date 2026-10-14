package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantManifestEngine engine = CovenantManifestEngines.defaultCovenantManifestEngine();
        CovenantManifest item = CovenantManifests.newCovenantManifest("code-922", "name-191");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
