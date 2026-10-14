package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationSummaryTest {
    @Test
    void startsInRequested() {
        ConsolidationSummary item = ConsolidationSummaries.newConsolidationSummary("code-547", "label-969");
        assertEquals(ConsolidationSummaryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ConsolidationSummary item = ConsolidationSummaries.newConsolidationSummary("code-547", "label-969");
        try {
            item.moveTo(ConsolidationSummaryStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationSummaryStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ConsolidationSummary item = ConsolidationSummaries.newConsolidationSummary("code-547", "label-969");
        item.setStatus(ConsolidationSummaryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationSummaryStatus.REQUESTED), "move");
    }
}
