package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotMetricTest {
    @Test
    void startsInIdle() {
        TaxLotMetric item = TaxLotMetrics.newTaxLotMetric("code-558", "name-523");
        assertEquals(TaxLotMetricStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        TaxLotMetric item = TaxLotMetrics.newTaxLotMetric("code-558", "name-523");
        try {
            item.moveTo(TaxLotMetricStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotMetricStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TaxLotMetric item = TaxLotMetrics.newTaxLotMetric("code-558", "name-523");
        item.setStatus(TaxLotMetricStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotMetricStatus.IDLE), "move");
    }
}
