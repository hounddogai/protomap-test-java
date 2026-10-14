package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCashPositionManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryCashPositionManifestEngine engine = PrimaryCashPositionManifestEngines.defaultPrimaryCashPositionManifestEngine();
        PrimaryCashPositionManifest item = PrimaryCashPositionManifests.newPrimaryCashPositionManifest("code-796", "name-934");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
