package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredExposureBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredExposureBundleEngine engine = TieredExposureBundleEngines.defaultTieredExposureBundleEngine(Flags.newRegistry());
        TieredExposureBundle item = TieredExposureBundles.newTieredExposureBundle("code-544", "name-22");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
