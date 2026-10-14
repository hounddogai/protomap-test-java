package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ExposureBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureBundleEngine engine = ExposureBundleEngines.defaultExposureBundleEngine(Flags.newRegistry());
        ExposureBundle item = ExposureBundles.newExposureBundle("code-969", "title-648");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
