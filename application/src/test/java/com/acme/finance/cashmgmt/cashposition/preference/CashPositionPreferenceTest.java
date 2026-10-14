package com.acme.finance.cashmgmt.cashposition.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionPreferenceTest {
    @Test
    void startsInIdle() {
        CashPositionPreference item = CashPositionPreferences.newCashPositionPreference("code-869", "label-816");
        assertEquals(CashPositionPreferenceStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        CashPositionPreference item = CashPositionPreferences.newCashPositionPreference("code-869", "label-816");
        try {
            item.moveTo(CashPositionPreferenceStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionPreferenceStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CashPositionPreference item = CashPositionPreferences.newCashPositionPreference("code-869", "label-816");
        item.setStatus(CashPositionPreferenceStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionPreferenceStatus.IDLE), "move");
    }
}
