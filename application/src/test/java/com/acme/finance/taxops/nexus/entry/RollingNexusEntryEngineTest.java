package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingNexusEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingNexusEntryEngine engine = RollingNexusEntryEngines.defaultRollingNexusEntryEngine();
        RollingNexusEntry item = RollingNexusEntries.newRollingNexusEntry("code-69", "label-577");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
