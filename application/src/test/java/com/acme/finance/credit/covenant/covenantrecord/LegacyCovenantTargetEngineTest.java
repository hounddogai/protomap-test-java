package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyCovenantTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyCovenantTargetEngine engine = LegacyCovenantTargetEngines.defaultLegacyCovenantTargetEngine(Flags.newRegistry());
        LegacyCovenantTarget item = LegacyCovenantTargets.newLegacyCovenantTarget("code-139", "title-532");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
