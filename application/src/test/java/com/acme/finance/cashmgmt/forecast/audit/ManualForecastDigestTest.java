package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualForecastDigestTest {
    @Test
    void startsInOpen() {
        ManualForecastDigest item = ManualForecastDigests.newManualForecastDigest("code-180", "title-637");
        assertEquals(ManualForecastDigestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ManualForecastDigest item = ManualForecastDigests.newManualForecastDigest("code-180", "title-637");
        try {
            item.moveTo(ManualForecastDigestStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualForecastDigestStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ManualForecastDigest item = ManualForecastDigests.newManualForecastDigest("code-180", "title-637");
        item.setStatus(ManualForecastDigestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualForecastDigestStatus.OPEN), "move");
    }
}
