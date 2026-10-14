package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BillingRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingRollupEngine engine = BillingRollupEngines.defaultBillingRollupEngine(Flags.newRegistry());
        BillingRollup item = BillingRollups.newBillingRollup("code-6", "name-907");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
