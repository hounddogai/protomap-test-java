package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedReconciliationCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedReconciliationCycleEngine engine = BatchedReconciliationCycleEngines.defaultBatchedReconciliationCycleEngine(Flags.newRegistry());
        BatchedReconciliationCycle item = BatchedReconciliationCycles.newBatchedReconciliationCycle("code-482", "label-569");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
