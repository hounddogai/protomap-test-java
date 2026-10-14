package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReconciliationVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationVarianceEngine engine = ReconciliationVarianceEngines.defaultReconciliationVarianceEngine(Flags.newRegistry());
        ReconciliationVariance item = ReconciliationVariances.newReconciliationVariance("code-416", "label-93");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
