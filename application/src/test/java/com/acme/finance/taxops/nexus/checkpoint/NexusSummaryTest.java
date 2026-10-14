package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusSummaryTest {
    @Test
    void startsInNew() {
        NexusSummary item = NexusSummaries.newNexusSummary("code-874", "name-860");
        assertEquals(NexusSummaryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        NexusSummary item = NexusSummaries.newNexusSummary("code-874", "name-860");
        try {
            item.moveTo(NexusSummaryStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusSummaryStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        NexusSummary item = NexusSummaries.newNexusSummary("code-874", "name-860");
        item.setStatus(NexusSummaryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusSummaryStatus.NEW), "move");
    }
}
