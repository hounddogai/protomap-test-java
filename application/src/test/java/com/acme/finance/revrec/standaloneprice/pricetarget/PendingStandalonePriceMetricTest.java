package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingStandalonePriceMetricTest {
    @Test
    void startsInRequested() {
        PendingStandalonePriceMetric item = PendingStandalonePriceMetrics.newPendingStandalonePriceMetric("code-400", "title-663");
        assertEquals(PendingStandalonePriceMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PendingStandalonePriceMetric item = PendingStandalonePriceMetrics.newPendingStandalonePriceMetric("code-400", "title-663");
        try {
            item.moveTo(PendingStandalonePriceMetricStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingStandalonePriceMetricStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PendingStandalonePriceMetric item = PendingStandalonePriceMetrics.newPendingStandalonePriceMetric("code-400", "title-663");
        item.setStatus(PendingStandalonePriceMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingStandalonePriceMetricStatus.REQUESTED), "move");
    }
}
