package com.acme.finance.cashmgmt.liquidity.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LiquidityOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityOverrideEngine engine = LiquidityOverrideEngines.defaultLiquidityOverrideEngine(Flags.newRegistry());
        LiquidityOverride item = LiquidityOverrides.newLiquidityOverride("code-795", "title-979");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
