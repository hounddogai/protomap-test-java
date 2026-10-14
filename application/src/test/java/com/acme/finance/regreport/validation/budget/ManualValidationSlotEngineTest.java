package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualValidationSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualValidationSlotEngine engine = ManualValidationSlotEngines.defaultManualValidationSlotEngine(Flags.newRegistry());
        ManualValidationSlot item = ManualValidationSlots.newManualValidationSlot("code-441", "title-872");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
