package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledAmortizationAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledAmortizationAssignmentEngine engine = ScheduledAmortizationAssignmentEngines.defaultScheduledAmortizationAssignmentEngine(Flags.newRegistry());
        ScheduledAmortizationAssignment item = ScheduledAmortizationAssignments.newScheduledAmortizationAssignment("code-913", "title-823");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
