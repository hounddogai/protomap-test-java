package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PolicyBreachAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachAdjustmentEngine engine = PolicyBreachAdjustmentEngines.defaultPolicyBreachAdjustmentEngine(Flags.newRegistry());
        PolicyBreachAdjustment item = PolicyBreachAdjustments.newPolicyBreachAdjustment("code-839", "name-20");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
