package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementPreferenceTest {
    @Test
    void startsInPlanned() {
        RemeasurementPreference item = RemeasurementPreferences.newRemeasurementPreference("code-619", "title-611");
        assertEquals(RemeasurementPreferenceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        RemeasurementPreference item = RemeasurementPreferences.newRemeasurementPreference("code-619", "title-611");
        try {
            item.moveTo(RemeasurementPreferenceStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementPreferenceStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RemeasurementPreference item = RemeasurementPreferences.newRemeasurementPreference("code-619", "title-611");
        item.setStatus(RemeasurementPreferenceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementPreferenceStatus.PLANNED), "move");
    }
}
