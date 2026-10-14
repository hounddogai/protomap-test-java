package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastManifestTest {
    @Test
    void startsInOpen() {
        ForecastManifest item = ForecastManifests.newForecastManifest("code-238", "name-953");
        assertEquals(ForecastManifestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        ForecastManifest item = ForecastManifests.newForecastManifest("code-238", "name-953");
        try {
            item.moveTo(ForecastManifestStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastManifestStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ForecastManifest item = ForecastManifests.newForecastManifest("code-238", "name-953");
        item.setStatus(ForecastManifestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastManifestStatus.OPEN), "move");
    }
}
