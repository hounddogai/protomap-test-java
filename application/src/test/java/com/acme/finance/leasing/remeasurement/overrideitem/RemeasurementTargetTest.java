package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementTargetTest {
    @Test
    void startsInOpen() {
        RemeasurementTarget item = RemeasurementTargets.newRemeasurementTarget("code-817", "title-79");
        assertEquals(RemeasurementTargetStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        RemeasurementTarget item = RemeasurementTargets.newRemeasurementTarget("code-817", "title-79");
        try {
            item.moveTo(RemeasurementTargetStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementTargetStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RemeasurementTarget item = RemeasurementTargets.newRemeasurementTarget("code-817", "title-79");
        item.setStatus(RemeasurementTargetStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementTargetStatus.OPEN), "move");
    }
}
