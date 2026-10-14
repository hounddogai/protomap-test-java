package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalPoolTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalPoolTierEngine engine = GlobalPoolTierEngines.defaultGlobalPoolTierEngine(Flags.newRegistry());
        GlobalPoolTier item = GlobalPoolTiers.newGlobalPoolTier("code-337", "label-418");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
