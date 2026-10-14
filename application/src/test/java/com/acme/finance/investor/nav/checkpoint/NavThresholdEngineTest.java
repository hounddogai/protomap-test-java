package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NavThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavThresholdEngine engine = NavThresholdEngines.defaultNavThresholdEngine(Flags.newRegistry());
        NavThreshold item = NavThresholds.newNavThreshold("code-603", "title-669");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
