package com.acme.finance.revrec.billing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BillingMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingMilestoneEngine engine = BillingMilestoneEngines.defaultBillingMilestoneEngine(Flags.newRegistry());
        BillingMilestone item = BillingMilestones.newBillingMilestone("code-587", "label-872");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
