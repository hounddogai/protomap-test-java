package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingMetricTest {
    @Test
    void startsInNew() {
        BillingMetric item = BillingMetrics.newBillingMetric("code-473", "title-29");
        assertEquals(BillingMetricStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        BillingMetric item = BillingMetrics.newBillingMetric("code-473", "title-29");
        try {
            item.moveTo(BillingMetricStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingMetricStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        BillingMetric item = BillingMetrics.newBillingMetric("code-473", "title-29");
        item.setStatus(BillingMetricStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingMetricStatus.NEW), "move");
    }
}
