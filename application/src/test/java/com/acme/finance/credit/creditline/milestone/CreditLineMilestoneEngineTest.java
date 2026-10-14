package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CreditLineMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineMilestoneEngine engine = CreditLineMilestoneEngines.defaultCreditLineMilestoneEngine(Flags.newRegistry());
        CreditLineMilestone item = CreditLineMilestones.newCreditLineMilestone("code-7", "name-505");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
