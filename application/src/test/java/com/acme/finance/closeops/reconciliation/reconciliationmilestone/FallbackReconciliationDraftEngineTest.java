package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackReconciliationDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackReconciliationDraftEngine engine = FallbackReconciliationDraftEngines.defaultFallbackReconciliationDraftEngine(Flags.newRegistry());
        FallbackReconciliationDraft item = FallbackReconciliationDrafts.newFallbackReconciliationDraft("code-619", "label-441");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
