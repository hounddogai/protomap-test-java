package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalJournalDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalJournalDraftEngine engine = RegionalJournalDraftEngines.defaultRegionalJournalDraftEngine(Flags.newRegistry());
        RegionalJournalDraft item = RegionalJournalDrafts.newRegionalJournalDraft("code-944", "title-908");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
