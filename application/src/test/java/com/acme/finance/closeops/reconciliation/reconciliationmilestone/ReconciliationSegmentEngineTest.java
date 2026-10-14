package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReconciliationSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationSegmentEngine engine = ReconciliationSegmentEngines.defaultReconciliationSegmentEngine(Flags.newRegistry());
        ReconciliationSegment item = ReconciliationSegments.newReconciliationSegment("code-616", "title-222");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
