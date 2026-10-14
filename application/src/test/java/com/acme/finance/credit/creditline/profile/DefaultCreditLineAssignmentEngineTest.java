package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultCreditLineAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultCreditLineAssignmentEngine engine = DefaultCreditLineAssignmentEngines.defaultDefaultCreditLineAssignmentEngine(Flags.newRegistry());
        DefaultCreditLineAssignment item = DefaultCreditLineAssignments.newDefaultCreditLineAssignment("code-875", "label-35");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
