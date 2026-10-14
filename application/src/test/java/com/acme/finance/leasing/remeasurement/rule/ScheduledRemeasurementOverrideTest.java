package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledRemeasurementOverrideTest {
    @Test
    void startsInCreated() {
        ScheduledRemeasurementOverride item = ScheduledRemeasurementOverrides.newScheduledRemeasurementOverride("code-664", "name-638");
        assertEquals(ScheduledRemeasurementOverrideStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ScheduledRemeasurementOverride item = ScheduledRemeasurementOverrides.newScheduledRemeasurementOverride("code-664", "name-638");
        try {
            item.moveTo(ScheduledRemeasurementOverrideStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledRemeasurementOverrideStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduledRemeasurementOverride item = ScheduledRemeasurementOverrides.newScheduledRemeasurementOverride("code-664", "name-638");
        item.setStatus(ScheduledRemeasurementOverrideStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledRemeasurementOverrideStatus.CREATED), "move");
    }
}
