package com.acme.finance.cashmgmt.forecast.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastDigestTest {
    @Test
    void startsInPlanned() {
        ForecastDigest item = ForecastDigests.newForecastDigest("code-989", "label-565");
        assertEquals(ForecastDigestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ForecastDigest item = ForecastDigests.newForecastDigest("code-989", "label-565");
        try {
            item.moveTo(ForecastDigestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastDigestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ForecastDigest item = ForecastDigests.newForecastDigest("code-989", "label-565");
        item.setStatus(ForecastDigestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastDigestStatus.PLANNED), "move");
    }
}
