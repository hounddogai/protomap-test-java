package com.acme.finance.closeops.journal.journalpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictJournalPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictJournalPreferenceEngine engine = StrictJournalPreferenceEngines.defaultStrictJournalPreferenceEngine(Flags.newRegistry());
        StrictJournalPreference item = StrictJournalPreferences.newStrictJournalPreference("code-28", "title-707");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
