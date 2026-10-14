package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingCovenantBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingCovenantBaselineEngine engine = RollingCovenantBaselineEngines.defaultRollingCovenantBaselineEngine(Flags.newRegistry());
        RollingCovenantBaseline item = RollingCovenantBaselines.newRollingCovenantBaseline("code-246", "title-49");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
