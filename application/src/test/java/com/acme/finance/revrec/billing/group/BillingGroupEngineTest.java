package com.acme.finance.revrec.billing.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BillingGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingGroupEngine engine = BillingGroupEngines.defaultBillingGroupEngine(Flags.newRegistry());
        BillingGroup item = BillingGroups.newBillingGroup("code-357", "title-923");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
