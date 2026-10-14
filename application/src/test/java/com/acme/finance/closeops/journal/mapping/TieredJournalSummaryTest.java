package com.acme.finance.closeops.journal.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredJournalSummaryTest {
    @Test
    void startsInCreated() {
        TieredJournalSummary item = TieredJournalSummaries.newTieredJournalSummary("code-469", "title-838");
        assertEquals(TieredJournalSummaryStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        TieredJournalSummary item = TieredJournalSummaries.newTieredJournalSummary("code-469", "title-838");
        try {
            item.moveTo(TieredJournalSummaryStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredJournalSummaryStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TieredJournalSummary item = TieredJournalSummaries.newTieredJournalSummary("code-469", "title-838");
        item.setStatus(TieredJournalSummaryStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredJournalSummaryStatus.CREATED), "move");
    }
}
