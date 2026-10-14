package com.acme.finance.revrec.schedule.schedulesummary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientScheduleSummaryTest {
    @Test
    void startsInPlanned() {
        LenientScheduleSummary item = LenientScheduleSummaries.newLenientScheduleSummary("code-802", "name-724");
        assertEquals(LenientScheduleSummaryStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        LenientScheduleSummary item = LenientScheduleSummaries.newLenientScheduleSummary("code-802", "name-724");
        try {
            item.moveTo(LenientScheduleSummaryStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientScheduleSummaryStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LenientScheduleSummary item = LenientScheduleSummaries.newLenientScheduleSummary("code-802", "name-724");
        item.setStatus(LenientScheduleSummaryStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientScheduleSummaryStatus.PLANNED), "move");
    }
}
