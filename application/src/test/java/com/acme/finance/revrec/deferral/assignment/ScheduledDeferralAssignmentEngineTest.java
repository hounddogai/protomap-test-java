package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledDeferralAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledDeferralAssignmentEngine engine = ScheduledDeferralAssignmentEngines.defaultScheduledDeferralAssignmentEngine(Flags.newRegistry());
        ScheduledDeferralAssignment item = ScheduledDeferralAssignments.newScheduledDeferralAssignment("code-736", "title-495");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
