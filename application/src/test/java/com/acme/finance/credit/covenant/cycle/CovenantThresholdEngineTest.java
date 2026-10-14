package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantThresholdEngine engine = CovenantThresholdEngines.defaultCovenantThresholdEngine(Flags.newRegistry());
        CovenantThreshold item = CovenantThresholds.newCovenantThreshold("code-114", "label-467");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
