package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalSummaryTest {
    @Test
    void startsInDraft() {
        RenewalSummary item = RenewalSummaries.newRenewalSummary("code-978", "name-153");
        assertEquals(RenewalSummaryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        RenewalSummary item = RenewalSummaries.newRenewalSummary("code-978", "name-153");
        try {
            item.moveTo(RenewalSummaryStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalSummaryStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RenewalSummary item = RenewalSummaries.newRenewalSummary("code-978", "name-153");
        item.setStatus(RenewalSummaryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalSummaryStatus.DRAFT), "move");
    }
}
