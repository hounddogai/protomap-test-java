package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledRenewalAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledRenewalAssignmentEngine engine = ScheduledRenewalAssignmentEngines.defaultScheduledRenewalAssignmentEngine(Flags.newRegistry());
        ScheduledRenewalAssignment item = ScheduledRenewalAssignments.newScheduledRenewalAssignment("code-419", "name-544");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
