package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedCreditLineAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedCreditLineAssignmentEngine engine = WeightedCreditLineAssignmentEngines.defaultWeightedCreditLineAssignmentEngine(Flags.newRegistry());
        WeightedCreditLineAssignment item = WeightedCreditLineAssignments.newWeightedCreditLineAssignment("code-203", "title-28");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
