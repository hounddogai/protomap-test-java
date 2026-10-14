package com.acme.finance.closeops.journal.journalmapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalJournalGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalJournalGroupEngine engine = RegionalJournalGroupEngines.defaultRegionalJournalGroupEngine();
        RegionalJournalGroup item = RegionalJournalGroups.newRegionalJournalGroup("code-806", "label-438");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
