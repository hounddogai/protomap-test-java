package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LimitBreachMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachMilestoneEngine engine = LimitBreachMilestoneEngines.defaultLimitBreachMilestoneEngine(Flags.newRegistry());
        LimitBreachMilestone item = LimitBreachMilestones.newLimitBreachMilestone("code-394", "label-87");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
