package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRemeasurementSummaryTest {
    @Test
    void startsInPlanned() {
        RollingRemeasurementSummary item = RollingRemeasurementSummaries.newRollingRemeasurementSummary("code-187", "title-940");
        assertEquals(RollingRemeasurementSummaryStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        RollingRemeasurementSummary item = RollingRemeasurementSummaries.newRollingRemeasurementSummary("code-187", "title-940");
        try {
            item.moveTo(RollingRemeasurementSummaryStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingRemeasurementSummaryStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RollingRemeasurementSummary item = RollingRemeasurementSummaries.newRollingRemeasurementSummary("code-187", "title-940");
        item.setStatus(RollingRemeasurementSummaryStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingRemeasurementSummaryStatus.PLANNED), "move");
    }
}
