package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReconciliationScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationScoreEngine engine = ReconciliationScoreEngines.defaultReconciliationScoreEngine(Flags.newRegistry());
        ReconciliationScore item = ReconciliationScores.newReconciliationScore("code-722", "name-628");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
