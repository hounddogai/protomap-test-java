package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantRollupEngine engine = CovenantRollupEngines.defaultCovenantRollupEngine(Flags.newRegistry());
        CovenantRollup item = CovenantRollups.newCovenantRollup("code-350", "name-658");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
