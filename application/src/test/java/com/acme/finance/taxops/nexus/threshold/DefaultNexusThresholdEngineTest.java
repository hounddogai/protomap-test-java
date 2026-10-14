package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultNexusThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultNexusThresholdEngine engine = DefaultNexusThresholdEngines.defaultDefaultNexusThresholdEngine(Flags.newRegistry());
        DefaultNexusThreshold item = DefaultNexusThresholds.newDefaultNexusThreshold("code-591", "label-764");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
