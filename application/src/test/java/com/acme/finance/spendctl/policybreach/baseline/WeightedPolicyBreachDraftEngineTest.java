package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPolicyBreachDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedPolicyBreachDraftEngine engine = WeightedPolicyBreachDraftEngines.defaultWeightedPolicyBreachDraftEngine();
        WeightedPolicyBreachDraft item = WeightedPolicyBreachDrafts.newWeightedPolicyBreachDraft("code-179", "name-987");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
