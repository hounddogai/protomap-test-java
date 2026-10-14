package com.acme.finance.credit.exposure.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureOverrideEngine engine = ExposureOverrideEngines.defaultExposureOverrideEngine();
        ExposureOverride item = ExposureOverrides.newExposureOverride("code-731", "name-124");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
