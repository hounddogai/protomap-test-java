package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverPreferenceTest {
    @Test
    void startsInRequested() {
        DriverPreference item = DriverPreferences.newDriverPreference("code-244", "label-348");
        assertEquals(DriverPreferenceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        DriverPreference item = DriverPreferences.newDriverPreference("code-244", "label-348");
        try {
            item.moveTo(DriverPreferenceStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverPreferenceStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        DriverPreference item = DriverPreferences.newDriverPreference("code-244", "label-348");
        item.setStatus(DriverPreferenceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverPreferenceStatus.REQUESTED), "move");
    }
}
