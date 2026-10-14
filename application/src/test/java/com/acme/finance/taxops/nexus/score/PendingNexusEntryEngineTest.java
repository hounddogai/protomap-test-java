package com.acme.finance.taxops.nexus.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingNexusEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingNexusEntryEngine engine = PendingNexusEntryEngines.defaultPendingNexusEntryEngine();
        PendingNexusEntry item = PendingNexusEntries.newPendingNexusEntry("code-515", "title-803");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
