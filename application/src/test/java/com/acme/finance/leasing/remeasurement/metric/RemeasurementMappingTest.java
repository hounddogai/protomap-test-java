package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementMappingTest {
    @Test
    void startsInOpen() {
        RemeasurementMapping item = RemeasurementMappings.newRemeasurementMapping("code-628", "title-974");
        assertEquals(RemeasurementMappingStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        RemeasurementMapping item = RemeasurementMappings.newRemeasurementMapping("code-628", "title-974");
        try {
            item.moveTo(RemeasurementMappingStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementMappingStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RemeasurementMapping item = RemeasurementMappings.newRemeasurementMapping("code-628", "title-974");
        item.setStatus(RemeasurementMappingStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementMappingStatus.OPEN), "move");
    }
}
