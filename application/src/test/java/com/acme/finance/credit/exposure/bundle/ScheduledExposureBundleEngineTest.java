package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledExposureBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledExposureBundleEngine engine = ScheduledExposureBundleEngines.defaultScheduledExposureBundleEngine(Flags.newRegistry());
        ScheduledExposureBundle item = ScheduledExposureBundles.newScheduledExposureBundle("code-909", "name-500");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
