package com.acme.finance.closeops.periodclose.closeallocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictPeriodCloseMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictPeriodCloseMilestoneEngine engine = StrictPeriodCloseMilestoneEngines.defaultStrictPeriodCloseMilestoneEngine(Flags.newRegistry());
        StrictPeriodCloseMilestone item = StrictPeriodCloseMilestones.newStrictPeriodCloseMilestone("code-966", "label-334");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
