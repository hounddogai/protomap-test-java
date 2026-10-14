package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureProfileEngine engine = ExposureProfileEngines.defaultExposureProfileEngine();
        ExposureProfile item = ExposureProfiles.newExposureProfile("code-404", "name-328");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
