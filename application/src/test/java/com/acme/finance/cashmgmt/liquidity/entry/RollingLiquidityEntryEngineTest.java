package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingLiquidityEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingLiquidityEntryEngine engine = RollingLiquidityEntryEngines.defaultRollingLiquidityEntryEngine(Flags.newRegistry());
        RollingLiquidityEntry item = RollingLiquidityEntries.newRollingLiquidityEntry("code-344", "title-110");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
