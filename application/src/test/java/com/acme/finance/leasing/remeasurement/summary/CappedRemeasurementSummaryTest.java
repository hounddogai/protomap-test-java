package com.acme.finance.leasing.remeasurement.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedRemeasurementSummaryTest {
    @Test
    void startsInRequested() {
        CappedRemeasurementSummary item = CappedRemeasurementSummaries.newCappedRemeasurementSummary("code-613", "label-740");
        assertEquals(CappedRemeasurementSummaryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        CappedRemeasurementSummary item = CappedRemeasurementSummaries.newCappedRemeasurementSummary("code-613", "label-740");
        try {
            item.moveTo(CappedRemeasurementSummaryStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedRemeasurementSummaryStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CappedRemeasurementSummary item = CappedRemeasurementSummaries.newCappedRemeasurementSummary("code-613", "label-740");
        item.setStatus(CappedRemeasurementSummaryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedRemeasurementSummaryStatus.REQUESTED), "move");
    }
}
