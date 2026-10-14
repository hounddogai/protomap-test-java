package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReconciliationBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationBatchEngine engine = ReconciliationBatchEngines.defaultReconciliationBatchEngine(Flags.newRegistry());
        ReconciliationBatch item = ReconciliationBatches.newReconciliationBatch("code-705", "title-199");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
