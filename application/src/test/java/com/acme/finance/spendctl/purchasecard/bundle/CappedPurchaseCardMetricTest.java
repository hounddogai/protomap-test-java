package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPurchaseCardMetricTest {
    @Test
    void startsInCreated() {
        CappedPurchaseCardMetric item = CappedPurchaseCardMetrics.newCappedPurchaseCardMetric("code-940", "title-512");
        assertEquals(CappedPurchaseCardMetricStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CappedPurchaseCardMetric item = CappedPurchaseCardMetrics.newCappedPurchaseCardMetric("code-940", "title-512");
        try {
            item.moveTo(CappedPurchaseCardMetricStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedPurchaseCardMetricStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CappedPurchaseCardMetric item = CappedPurchaseCardMetrics.newCappedPurchaseCardMetric("code-940", "title-512");
        item.setStatus(CappedPurchaseCardMetricStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedPurchaseCardMetricStatus.CREATED), "move");
    }
}
