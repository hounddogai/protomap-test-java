package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingSummaryTest {
    @Test
    void startsInNew() {
        FilingSummary item = FilingSummaries.newFilingSummary("code-349", "name-347");
        assertEquals(FilingSummaryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        FilingSummary item = FilingSummaries.newFilingSummary("code-349", "name-347");
        try {
            item.moveTo(FilingSummaryStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingSummaryStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FilingSummary item = FilingSummaries.newFilingSummary("code-349", "name-347");
        item.setStatus(FilingSummaryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingSummaryStatus.NEW), "move");
    }
}
