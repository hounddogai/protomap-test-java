package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientLimitBreachPreferenceTest {
    @Test
    void startsInIdle() {
        LenientLimitBreachPreference item = LenientLimitBreachPreferences.newLenientLimitBreachPreference("code-946", "label-606");
        assertEquals(LenientLimitBreachPreferenceStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        LenientLimitBreachPreference item = LenientLimitBreachPreferences.newLenientLimitBreachPreference("code-946", "label-606");
        try {
            item.moveTo(LenientLimitBreachPreferenceStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientLimitBreachPreferenceStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LenientLimitBreachPreference item = LenientLimitBreachPreferences.newLenientLimitBreachPreference("code-946", "label-606");
        item.setStatus(LenientLimitBreachPreferenceStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientLimitBreachPreferenceStatus.IDLE), "move");
    }
}
