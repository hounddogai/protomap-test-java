package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardSummaryTest {
    @Test
    void startsInNew() {
        PurchaseCardSummary item = PurchaseCardSummaries.newPurchaseCardSummary("code-754", "name-238");
        assertEquals(PurchaseCardSummaryStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PurchaseCardSummary item = PurchaseCardSummaries.newPurchaseCardSummary("code-754", "name-238");
        try {
            item.moveTo(PurchaseCardSummaryStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardSummaryStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PurchaseCardSummary item = PurchaseCardSummaries.newPurchaseCardSummary("code-754", "name-238");
        item.setStatus(PurchaseCardSummaryStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardSummaryStatus.NEW), "move");
    }
}
