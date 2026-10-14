package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingRightOfUseMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingRightOfUseMilestoneEngine engine = RollingRightOfUseMilestoneEngines.defaultRollingRightOfUseMilestoneEngine(Flags.newRegistry());
        RollingRightOfUseMilestone item = RollingRightOfUseMilestones.newRollingRightOfUseMilestone("code-985", "label-481");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
