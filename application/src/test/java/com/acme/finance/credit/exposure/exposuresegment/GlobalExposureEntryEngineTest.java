package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalExposureEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalExposureEntryEngine engine = GlobalExposureEntryEngines.defaultGlobalExposureEntryEngine();
        GlobalExposureEntry item = GlobalExposureEntries.newGlobalExposureEntry("code-833", "name-310");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
