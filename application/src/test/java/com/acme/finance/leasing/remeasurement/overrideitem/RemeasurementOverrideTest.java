package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementOverrideTest {
    @Test
    void startsInOpen() {
        RemeasurementOverride item = RemeasurementOverrides.newRemeasurementOverride("code-864", "title-980");
        assertEquals(RemeasurementOverrideStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        RemeasurementOverride item = RemeasurementOverrides.newRemeasurementOverride("code-864", "title-980");
        try {
            item.moveTo(RemeasurementOverrideStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementOverrideStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RemeasurementOverride item = RemeasurementOverrides.newRemeasurementOverride("code-864", "title-980");
        item.setStatus(RemeasurementOverrideStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementOverrideStatus.OPEN), "move");
    }
}
