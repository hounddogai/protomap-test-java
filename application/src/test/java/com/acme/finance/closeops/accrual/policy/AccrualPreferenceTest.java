package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualPreferenceTest {
    @Test
    void startsInNew() {
        AccrualPreference item = AccrualPreferences.newAccrualPreference("code-602", "title-579");
        assertEquals(AccrualPreferenceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        AccrualPreference item = AccrualPreferences.newAccrualPreference("code-602", "title-579");
        try {
            item.moveTo(AccrualPreferenceStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualPreferenceStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AccrualPreference item = AccrualPreferences.newAccrualPreference("code-602", "title-579");
        item.setStatus(AccrualPreferenceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualPreferenceStatus.NEW), "move");
    }
}
