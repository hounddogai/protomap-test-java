package com.acme.finance.closeops.journal.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedJournalAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedJournalAuditEngine engine = WeightedJournalAuditEngines.defaultWeightedJournalAuditEngine();
        WeightedJournalAudit item = WeightedJournalAudits.newWeightedJournalAudit("code-143", "title-428");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
