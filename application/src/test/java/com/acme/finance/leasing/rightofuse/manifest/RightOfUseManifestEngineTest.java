package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RightOfUseManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseManifestEngine engine = RightOfUseManifestEngines.defaultRightOfUseManifestEngine(Flags.newRegistry());
        RightOfUseManifest item = RightOfUseManifests.newRightOfUseManifest("code-361", "title-510");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
