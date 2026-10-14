package com.acme.finance.leasing.remeasurement.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RemeasurementSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementSlotEngine engine = RemeasurementSlotEngines.defaultRemeasurementSlotEngine(Flags.newRegistry());
        RemeasurementSlot item = RemeasurementSlots.newRemeasurementSlot("code-191", "name-617");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
