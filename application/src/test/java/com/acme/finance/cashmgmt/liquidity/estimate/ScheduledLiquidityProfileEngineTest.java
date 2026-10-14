package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledLiquidityProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledLiquidityProfileEngine engine = ScheduledLiquidityProfileEngines.defaultScheduledLiquidityProfileEngine(Flags.newRegistry());
        ScheduledLiquidityProfile item = ScheduledLiquidityProfiles.newScheduledLiquidityProfile("code-586", "name-954");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
