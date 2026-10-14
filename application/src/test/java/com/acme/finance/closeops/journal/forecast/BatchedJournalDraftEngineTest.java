package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedJournalDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedJournalDraftEngine engine = BatchedJournalDraftEngines.defaultBatchedJournalDraftEngine(Flags.newRegistry());
        BatchedJournalDraft item = BatchedJournalDrafts.newBatchedJournalDraft("code-912", "name-99");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
