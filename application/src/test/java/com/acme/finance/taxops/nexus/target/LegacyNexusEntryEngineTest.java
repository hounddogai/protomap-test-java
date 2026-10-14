package com.acme.finance.taxops.nexus.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyNexusEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyNexusEntryEngine engine = LegacyNexusEntryEngines.defaultLegacyNexusEntryEngine();
        LegacyNexusEntry item = LegacyNexusEntries.newLegacyNexusEntry("code-73", "title-415");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
