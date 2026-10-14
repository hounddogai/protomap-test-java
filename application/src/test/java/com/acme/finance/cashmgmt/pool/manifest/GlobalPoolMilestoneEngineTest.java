package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalPoolMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalPoolMilestoneEngine engine = GlobalPoolMilestoneEngines.defaultGlobalPoolMilestoneEngine(Flags.newRegistry());
        GlobalPoolMilestone item = GlobalPoolMilestones.newGlobalPoolMilestone("code-276", "label-139");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
