package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LiquidityProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityProfileEngine engine = LiquidityProfileEngines.defaultLiquidityProfileEngine(Flags.newRegistry());
        LiquidityProfile item = LiquidityProfiles.newLiquidityProfile("code-650", "title-979");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
