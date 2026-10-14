package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedPolicyBreachOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedPolicyBreachOverrideEngine engine = BatchedPolicyBreachOverrideEngines.defaultBatchedPolicyBreachOverrideEngine(Flags.newRegistry());
        BatchedPolicyBreachOverride item = BatchedPolicyBreachOverrides.newBatchedPolicyBreachOverride("code-699", "title-903");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
