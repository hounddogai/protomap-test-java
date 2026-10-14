package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NexusEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NexusEntryEngine engine = NexusEntryEngines.defaultNexusEntryEngine(Flags.newRegistry());
        NexusEntry item = NexusEntries.newNexusEntry("code-801", "label-55");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
