package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPurchaseCardMetricTest {
    @Test
    void startsInRequested() {
        GlobalPurchaseCardMetric item = GlobalPurchaseCardMetrics.newGlobalPurchaseCardMetric("code-472", "label-916");
        assertEquals(GlobalPurchaseCardMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        GlobalPurchaseCardMetric item = GlobalPurchaseCardMetrics.newGlobalPurchaseCardMetric("code-472", "label-916");
        try {
            item.moveTo(GlobalPurchaseCardMetricStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPurchaseCardMetricStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalPurchaseCardMetric item = GlobalPurchaseCardMetrics.newGlobalPurchaseCardMetric("code-472", "label-916");
        item.setStatus(GlobalPurchaseCardMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPurchaseCardMetricStatus.REQUESTED), "move");
    }
}
