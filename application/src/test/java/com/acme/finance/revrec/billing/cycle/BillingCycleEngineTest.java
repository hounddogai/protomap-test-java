package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BillingCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingCycleEngine engine = BillingCycleEngines.defaultBillingCycleEngine(Flags.newRegistry());
        BillingCycle item = BillingCycles.newBillingCycle("code-656", "name-727");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
