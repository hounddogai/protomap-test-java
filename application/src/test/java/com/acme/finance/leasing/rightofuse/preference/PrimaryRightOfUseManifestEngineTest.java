package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryRightOfUseManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryRightOfUseManifestEngine engine = PrimaryRightOfUseManifestEngines.defaultPrimaryRightOfUseManifestEngine(Flags.newRegistry());
        PrimaryRightOfUseManifest item = PrimaryRightOfUseManifests.newPrimaryRightOfUseManifest("code-617", "title-15");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
