package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DistributionMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionMilestoneEngine engine = DistributionMilestoneEngines.defaultDistributionMilestoneEngine(Flags.newRegistry());
        DistributionMilestone item = DistributionMilestones.newDistributionMilestone("code-553", "name-13");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
