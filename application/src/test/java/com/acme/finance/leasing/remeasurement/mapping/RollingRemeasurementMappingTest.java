package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRemeasurementMappingTest {
    @Test
    void startsInRequested() {
        RollingRemeasurementMapping item = RollingRemeasurementMappings.newRollingRemeasurementMapping("code-894", "name-233");
        assertEquals(RollingRemeasurementMappingStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RollingRemeasurementMapping item = RollingRemeasurementMappings.newRollingRemeasurementMapping("code-894", "name-233");
        try {
            item.moveTo(RollingRemeasurementMappingStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingRemeasurementMappingStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingRemeasurementMapping item = RollingRemeasurementMappings.newRollingRemeasurementMapping("code-894", "name-233");
        item.setStatus(RollingRemeasurementMappingStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingRemeasurementMappingStatus.REQUESTED), "move");
    }
}
