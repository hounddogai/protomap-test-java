package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalReconciliationSummaryTest {
    @Test
    void startsInDraft() {
        GlobalReconciliationSummary item = GlobalReconciliationSummaries.newGlobalReconciliationSummary("code-453", "title-131");
        assertEquals(GlobalReconciliationSummaryStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        GlobalReconciliationSummary item = GlobalReconciliationSummaries.newGlobalReconciliationSummary("code-453", "title-131");
        try {
            item.moveTo(GlobalReconciliationSummaryStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalReconciliationSummaryStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        GlobalReconciliationSummary item = GlobalReconciliationSummaries.newGlobalReconciliationSummary("code-453", "title-131");
        item.setStatus(GlobalReconciliationSummaryStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalReconciliationSummaryStatus.DRAFT), "move");
    }
}
