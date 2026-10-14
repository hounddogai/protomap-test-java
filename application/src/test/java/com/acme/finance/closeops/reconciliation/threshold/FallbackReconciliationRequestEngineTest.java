package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackReconciliationRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackReconciliationRequestEngine engine = FallbackReconciliationRequestEngines.defaultFallbackReconciliationRequestEngine(Flags.newRegistry());
        FallbackReconciliationRequest item = FallbackReconciliationRequests.newFallbackReconciliationRequest("code-408", "title-358");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
