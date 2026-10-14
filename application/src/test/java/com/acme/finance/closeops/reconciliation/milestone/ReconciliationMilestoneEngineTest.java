package com.acme.finance.closeops.reconciliation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReconciliationMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationMilestoneEngine engine = ReconciliationMilestoneEngines.defaultReconciliationMilestoneEngine(Flags.newRegistry());
        ReconciliationMilestone item = ReconciliationMilestones.newReconciliationMilestone("code-588", "label-31");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
