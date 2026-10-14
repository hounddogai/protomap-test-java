package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientReconciliationSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientReconciliationSummaryEngine engine = LenientReconciliationSummaryEngines.defaultLenientReconciliationSummaryEngine(Flags.newRegistry());
        LenientReconciliationSummary item = LenientReconciliationSummaries.newLenientReconciliationSummary("code-568", "label-654");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
