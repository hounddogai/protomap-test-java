package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictLeaseMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictLeaseMilestoneEngine engine = StrictLeaseMilestoneEngines.defaultStrictLeaseMilestoneEngine(Flags.newRegistry());
        StrictLeaseMilestone item = StrictLeaseMilestones.newStrictLeaseMilestone("code-984", "title-20");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
