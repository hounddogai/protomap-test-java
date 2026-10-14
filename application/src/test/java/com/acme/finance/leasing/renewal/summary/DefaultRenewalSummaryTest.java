package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultRenewalSummaryTest {
    @Test
    void startsInDraft() {
        DefaultRenewalSummary item = DefaultRenewalSummaries.newDefaultRenewalSummary("code-267", "title-610");
        assertEquals(DefaultRenewalSummaryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        DefaultRenewalSummary item = DefaultRenewalSummaries.newDefaultRenewalSummary("code-267", "title-610");
        try {
            item.moveTo(DefaultRenewalSummaryStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultRenewalSummaryStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DefaultRenewalSummary item = DefaultRenewalSummaries.newDefaultRenewalSummary("code-267", "title-610");
        item.setStatus(DefaultRenewalSummaryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultRenewalSummaryStatus.DRAFT), "move");
    }
}
