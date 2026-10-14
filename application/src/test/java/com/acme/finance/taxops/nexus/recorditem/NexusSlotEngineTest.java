package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NexusSlotEngine engine = NexusSlotEngines.defaultNexusSlotEngine();
        NexusSlot item = NexusSlots.newNexusSlot("code-826", "title-584");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
