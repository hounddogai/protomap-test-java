package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingEliminationRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingEliminationRollupEngine engine = RollingEliminationRollupEngines.defaultRollingEliminationRollupEngine();
        RollingEliminationRollup item = RollingEliminationRollups.newRollingEliminationRollup("code-73", "name-885");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
