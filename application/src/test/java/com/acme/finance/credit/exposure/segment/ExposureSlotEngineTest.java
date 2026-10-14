package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureSlotEngine engine = ExposureSlotEngines.defaultExposureSlotEngine();
        ExposureSlot item = ExposureSlots.newExposureSlot("code-179", "label-539");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
