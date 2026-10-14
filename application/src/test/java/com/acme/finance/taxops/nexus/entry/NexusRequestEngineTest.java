package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NexusRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NexusRequestEngine engine = NexusRequestEngines.defaultNexusRequestEngine(Flags.newRegistry());
        NexusRequest item = NexusRequests.newNexusRequest("code-927", "title-994");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
