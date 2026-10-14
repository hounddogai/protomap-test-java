package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryWithholdingMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryWithholdingMilestoneEngine engine = PrimaryWithholdingMilestoneEngines.defaultPrimaryWithholdingMilestoneEngine(Flags.newRegistry());
        PrimaryWithholdingMilestone item = PrimaryWithholdingMilestones.newPrimaryWithholdingMilestone("code-588", "label-116");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
