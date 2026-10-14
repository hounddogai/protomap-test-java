package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineMetricTest {
    @Test
    void startsInIdle() {
        CreditLineMetric item = CreditLineMetrics.newCreditLineMetric("code-651", "label-400");
        assertEquals(CreditLineMetricStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        CreditLineMetric item = CreditLineMetrics.newCreditLineMetric("code-651", "label-400");
        try {
            item.moveTo(CreditLineMetricStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineMetricStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CreditLineMetric item = CreditLineMetrics.newCreditLineMetric("code-651", "label-400");
        item.setStatus(CreditLineMetricStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineMetricStatus.IDLE), "move");
    }
}
