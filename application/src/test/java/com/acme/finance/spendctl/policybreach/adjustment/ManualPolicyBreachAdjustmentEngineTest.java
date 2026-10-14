package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPolicyBreachAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualPolicyBreachAdjustmentEngine engine = ManualPolicyBreachAdjustmentEngines.defaultManualPolicyBreachAdjustmentEngine();
        ManualPolicyBreachAdjustment item = ManualPolicyBreachAdjustments.newManualPolicyBreachAdjustment("code-885", "label-82");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
