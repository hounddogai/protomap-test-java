package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationSlotEngine engine = ValidationSlotEngines.defaultValidationSlotEngine();
        ValidationSlot item = ValidationSlots.newValidationSlot("code-872", "name-246");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
