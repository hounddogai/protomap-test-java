package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleSummaryTest {
    @Test
    void startsInCreated() {
        ScheduleSummary item = ScheduleSummaries.newScheduleSummary("code-428", "name-262");
        assertEquals(ScheduleSummaryStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ScheduleSummary item = ScheduleSummaries.newScheduleSummary("code-428", "name-262");
        try {
            item.moveTo(ScheduleSummaryStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleSummaryStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduleSummary item = ScheduleSummaries.newScheduleSummary("code-428", "name-262");
        item.setStatus(ScheduleSummaryStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleSummaryStatus.CREATED), "move");
    }
}
