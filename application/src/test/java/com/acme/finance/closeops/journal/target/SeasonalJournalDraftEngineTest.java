package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalJournalDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalJournalDraftEngine engine = SeasonalJournalDraftEngines.defaultSeasonalJournalDraftEngine();
        SeasonalJournalDraft item = SeasonalJournalDrafts.newSeasonalJournalDraft("code-171", "title-549");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
