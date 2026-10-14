package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientReconciliationSummaryTest {
    @Test
    void startsInCreated() {
        LenientReconciliationSummary item = LenientReconciliationSummaries.newLenientReconciliationSummary("code-568", "label-654");
        assertEquals(LenientReconciliationSummaryStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LenientReconciliationSummary item = LenientReconciliationSummaries.newLenientReconciliationSummary("code-568", "label-654");
        try {
            item.moveTo(LenientReconciliationSummaryStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientReconciliationSummaryStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LenientReconciliationSummary item = LenientReconciliationSummaries.newLenientReconciliationSummary("code-568", "label-654");
        item.setStatus(LenientReconciliationSummaryStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientReconciliationSummaryStatus.CREATED), "move");
    }
}
