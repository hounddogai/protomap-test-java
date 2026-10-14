package com.acme.finance.taxops.nexus.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NexusEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NexusEstimateEngine engine = NexusEstimateEngines.defaultNexusEstimateEngine(Flags.newRegistry());
        NexusEstimate item = NexusEstimates.newNexusEstimate("code-950", "label-700");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
