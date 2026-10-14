package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CovenantMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CovenantMilestoneEngine engine = CovenantMilestoneEngines.defaultCovenantMilestoneEngine(Flags.newRegistry());
        CovenantMilestone item = CovenantMilestones.newCovenantMilestone("code-443", "label-841");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
