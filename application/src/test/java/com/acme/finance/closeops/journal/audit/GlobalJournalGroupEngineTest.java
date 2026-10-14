package com.acme.finance.closeops.journal.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalJournalGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalJournalGroupEngine engine = GlobalJournalGroupEngines.defaultGlobalJournalGroupEngine();
        GlobalJournalGroup item = GlobalJournalGroups.newGlobalJournalGroup("code-437", "name-974");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
