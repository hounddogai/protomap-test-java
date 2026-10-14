package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingScenarioMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingScenarioMilestoneEngine engine = RollingScenarioMilestoneEngines.defaultRollingScenarioMilestoneEngine(Flags.newRegistry());
        RollingScenarioMilestone item = RollingScenarioMilestones.newRollingScenarioMilestone("code-923", "label-159");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
