package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedScheduleSummaryTest {
    @Test
    void startsInOpen() {
        CappedScheduleSummary item = CappedScheduleSummaries.newCappedScheduleSummary("code-457", "title-798");
        assertEquals(CappedScheduleSummaryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        CappedScheduleSummary item = CappedScheduleSummaries.newCappedScheduleSummary("code-457", "title-798");
        try {
            item.moveTo(CappedScheduleSummaryStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedScheduleSummaryStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedScheduleSummary item = CappedScheduleSummaries.newCappedScheduleSummary("code-457", "title-798");
        item.setStatus(CappedScheduleSummaryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedScheduleSummaryStatus.OPEN), "move");
    }
}
