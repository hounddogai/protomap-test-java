package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardMetricTest {
    @Test
    void startsInRequested() {
        PurchaseCardMetric item = PurchaseCardMetrics.newPurchaseCardMetric("code-502", "label-834");
        assertEquals(PurchaseCardMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PurchaseCardMetric item = PurchaseCardMetrics.newPurchaseCardMetric("code-502", "label-834");
        try {
            item.moveTo(PurchaseCardMetricStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardMetricStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PurchaseCardMetric item = PurchaseCardMetrics.newPurchaseCardMetric("code-502", "label-834");
        item.setStatus(PurchaseCardMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardMetricStatus.REQUESTED), "move");
    }
}
