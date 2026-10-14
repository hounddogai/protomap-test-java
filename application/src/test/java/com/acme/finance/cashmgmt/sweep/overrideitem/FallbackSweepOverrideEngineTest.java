package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackSweepOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackSweepOverrideEngine engine = FallbackSweepOverrideEngines.defaultFallbackSweepOverrideEngine(Flags.newRegistry());
        FallbackSweepOverride item = FallbackSweepOverrides.newFallbackSweepOverride("code-487", "name-522");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
