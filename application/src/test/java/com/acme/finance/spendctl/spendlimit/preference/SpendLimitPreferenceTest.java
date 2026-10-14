package com.acme.finance.spendctl.spendlimit.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitPreferenceTest {
    @Test
    void startsInIdle() {
        SpendLimitPreference item = SpendLimitPreferences.newSpendLimitPreference("code-608", "title-3");
        assertEquals(SpendLimitPreferenceStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        SpendLimitPreference item = SpendLimitPreferences.newSpendLimitPreference("code-608", "title-3");
        try {
            item.moveTo(SpendLimitPreferenceStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitPreferenceStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SpendLimitPreference item = SpendLimitPreferences.newSpendLimitPreference("code-608", "title-3");
        item.setStatus(SpendLimitPreferenceStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitPreferenceStatus.IDLE), "move");
    }
}
