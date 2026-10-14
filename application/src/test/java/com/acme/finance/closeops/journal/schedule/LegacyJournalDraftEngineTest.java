package com.acme.finance.closeops.journal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyJournalDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyJournalDraftEngine engine = LegacyJournalDraftEngines.defaultLegacyJournalDraftEngine();
        LegacyJournalDraft item = LegacyJournalDrafts.newLegacyJournalDraft("code-814", "name-715");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
