package com.acme.finance.regreport.statutoryreturn.returndraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingStatutoryReturnSummaryTest {
    @Test
    void startsInProposed() {
        RollingStatutoryReturnSummary item = RollingStatutoryReturnSummaries.newRollingStatutoryReturnSummary("code-671", "name-274");
        assertEquals(RollingStatutoryReturnSummaryStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RollingStatutoryReturnSummary item = RollingStatutoryReturnSummaries.newRollingStatutoryReturnSummary("code-671", "name-274");
        try {
            item.moveTo(RollingStatutoryReturnSummaryStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingStatutoryReturnSummaryStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingStatutoryReturnSummary item = RollingStatutoryReturnSummaries.newRollingStatutoryReturnSummary("code-671", "name-274");
        item.setStatus(RollingStatutoryReturnSummaryStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingStatutoryReturnSummaryStatus.PROPOSED), "move");
    }
}
