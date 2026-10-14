package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NexusSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NexusSegmentEngine engine = NexusSegmentEngines.defaultNexusSegmentEngine(Flags.newRegistry());
        NexusSegment item = NexusSegments.newNexusSegment("code-340", "name-258");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
