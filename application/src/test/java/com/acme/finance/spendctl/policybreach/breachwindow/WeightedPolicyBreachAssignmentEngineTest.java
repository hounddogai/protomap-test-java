package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedPolicyBreachAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedPolicyBreachAssignmentEngine engine = WeightedPolicyBreachAssignmentEngines.defaultWeightedPolicyBreachAssignmentEngine(Flags.newRegistry());
        WeightedPolicyBreachAssignment item = WeightedPolicyBreachAssignments.newWeightedPolicyBreachAssignment("code-910", "label-517");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
