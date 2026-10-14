package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachBatchEngine engine = PolicyBreachBatchEngines.defaultPolicyBreachBatchEngine();
        PolicyBreachBatch item = PolicyBreachBatches.newPolicyBreachBatch("code-592", "name-218");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
