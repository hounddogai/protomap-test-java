package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveCreditLineManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveCreditLineManifestEngine engine = AdaptiveCreditLineManifestEngines.defaultAdaptiveCreditLineManifestEngine(Flags.newRegistry());
        AdaptiveCreditLineManifest item = AdaptiveCreditLineManifests.newAdaptiveCreditLineManifest("code-744", "label-562");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
