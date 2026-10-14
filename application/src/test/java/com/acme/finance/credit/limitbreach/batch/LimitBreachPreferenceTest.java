package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachPreferenceTest {
    @Test
    void startsInPlanned() {
        LimitBreachPreference item = LimitBreachPreferences.newLimitBreachPreference("code-928", "name-342");
        assertEquals(LimitBreachPreferenceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        LimitBreachPreference item = LimitBreachPreferences.newLimitBreachPreference("code-928", "name-342");
        try {
            item.moveTo(LimitBreachPreferenceStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachPreferenceStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LimitBreachPreference item = LimitBreachPreferences.newLimitBreachPreference("code-928", "name-342");
        item.setStatus(LimitBreachPreferenceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachPreferenceStatus.PLANNED), "move");
    }
}
