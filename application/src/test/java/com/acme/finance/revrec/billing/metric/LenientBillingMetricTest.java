package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientBillingMetricTest {
    @Test
    void startsInNew() {
        LenientBillingMetric item = LenientBillingMetrics.newLenientBillingMetric("code-977", "label-233");
        assertEquals(LenientBillingMetricStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        LenientBillingMetric item = LenientBillingMetrics.newLenientBillingMetric("code-977", "label-233");
        try {
            item.moveTo(LenientBillingMetricStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientBillingMetricStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientBillingMetric item = LenientBillingMetrics.newLenientBillingMetric("code-977", "label-233");
        item.setStatus(LenientBillingMetricStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientBillingMetricStatus.NEW), "move");
    }
}
