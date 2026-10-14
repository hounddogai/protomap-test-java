package com.acme.finance.leasing.remeasurement.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementSummaryTest {
    @Test
    void startsInIdle() {
        RemeasurementSummary item = RemeasurementSummaries.newRemeasurementSummary("code-470", "title-741");
        assertEquals(RemeasurementSummaryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RemeasurementSummary item = RemeasurementSummaries.newRemeasurementSummary("code-470", "title-741");
        try {
            item.moveTo(RemeasurementSummaryStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementSummaryStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RemeasurementSummary item = RemeasurementSummaries.newRemeasurementSummary("code-470", "title-741");
        item.setStatus(RemeasurementSummaryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementSummaryStatus.IDLE), "move");
    }
}
