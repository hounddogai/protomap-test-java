package com.acme.finance.cashmgmt.liquidity.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LiquidityGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LiquidityGroupEngine engine = LiquidityGroupEngines.defaultLiquidityGroupEngine(Flags.newRegistry());
        LiquidityGroup item = LiquidityGroups.newLiquidityGroup("code-517", "title-792");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
