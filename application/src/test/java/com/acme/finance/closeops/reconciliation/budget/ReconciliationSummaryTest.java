package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationSummaryTest {
    @Test
    void startsInCreated() {
        ReconciliationSummary item = ReconciliationSummaries.newReconciliationSummary("code-739", "name-628");
        assertEquals(ReconciliationSummaryStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ReconciliationSummary item = ReconciliationSummaries.newReconciliationSummary("code-739", "name-628");
        try {
            item.moveTo(ReconciliationSummaryStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationSummaryStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ReconciliationSummary item = ReconciliationSummaries.newReconciliationSummary("code-739", "name-628");
        item.setStatus(ReconciliationSummaryStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationSummaryStatus.CREATED), "move");
    }
}
