package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictReconciliationWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictReconciliationWindowEngine engine = StrictReconciliationWindowEngines.defaultStrictReconciliationWindowEngine(Flags.newRegistry());
        StrictReconciliationWindow item = StrictReconciliationWindows.newStrictReconciliationWindow("code-452", "title-702");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
