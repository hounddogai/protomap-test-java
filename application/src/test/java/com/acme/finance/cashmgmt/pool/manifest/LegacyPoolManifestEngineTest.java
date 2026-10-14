package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyPoolManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyPoolManifestEngine engine = LegacyPoolManifestEngines.defaultLegacyPoolManifestEngine(Flags.newRegistry());
        LegacyPoolManifest item = LegacyPoolManifests.newLegacyPoolManifest("code-142", "label-614");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
