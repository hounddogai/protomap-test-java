package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingRenewalMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingRenewalMilestoneEngine engine = RollingRenewalMilestoneEngines.defaultRollingRenewalMilestoneEngine(Flags.newRegistry());
        RollingRenewalMilestone item = RollingRenewalMilestones.newRollingRenewalMilestone("code-570", "name-351");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
