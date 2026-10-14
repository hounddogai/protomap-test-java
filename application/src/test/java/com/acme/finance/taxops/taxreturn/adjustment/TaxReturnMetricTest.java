package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnMetricTest {
    @Test
    void startsInRequested() {
        TaxReturnMetric item = TaxReturnMetrics.newTaxReturnMetric("code-762", "label-595");
        assertEquals(TaxReturnMetricStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        TaxReturnMetric item = TaxReturnMetrics.newTaxReturnMetric("code-762", "label-595");
        try {
            item.moveTo(TaxReturnMetricStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnMetricStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TaxReturnMetric item = TaxReturnMetrics.newTaxReturnMetric("code-762", "label-595");
        item.setStatus(TaxReturnMetricStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnMetricStatus.REQUESTED), "move");
    }
}
