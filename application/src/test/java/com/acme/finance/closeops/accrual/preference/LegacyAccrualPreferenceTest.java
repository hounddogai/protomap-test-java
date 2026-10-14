package com.acme.finance.closeops.accrual.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAccrualPreferenceTest {
    @Test
    void startsInPlanned() {
        LegacyAccrualPreference item = LegacyAccrualPreferences.newLegacyAccrualPreference("code-913", "label-965");
        assertEquals(LegacyAccrualPreferenceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        LegacyAccrualPreference item = LegacyAccrualPreferences.newLegacyAccrualPreference("code-913", "label-965");
        try {
            item.moveTo(LegacyAccrualPreferenceStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyAccrualPreferenceStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LegacyAccrualPreference item = LegacyAccrualPreferences.newLegacyAccrualPreference("code-913", "label-965");
        item.setStatus(LegacyAccrualPreferenceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyAccrualPreferenceStatus.PLANNED), "move");
    }
}
