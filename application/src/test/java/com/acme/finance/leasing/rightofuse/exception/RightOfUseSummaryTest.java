package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseSummaryTest {
    @Test
    void startsInCreated() {
        RightOfUseSummary item = RightOfUseSummaries.newRightOfUseSummary("code-32", "name-222");
        assertEquals(RightOfUseSummaryStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        RightOfUseSummary item = RightOfUseSummaries.newRightOfUseSummary("code-32", "name-222");
        try {
            item.moveTo(RightOfUseSummaryStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseSummaryStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RightOfUseSummary item = RightOfUseSummaries.newRightOfUseSummary("code-32", "name-222");
        item.setStatus(RightOfUseSummaryStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseSummaryStatus.CREATED), "move");
    }
}
