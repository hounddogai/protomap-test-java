package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AmortizationAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationAssignmentEngine engine = AmortizationAssignmentEngines.defaultAmortizationAssignmentEngine(Flags.newRegistry());
        AmortizationAssignment item = AmortizationAssignments.newAmortizationAssignment("code-828", "label-851");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
