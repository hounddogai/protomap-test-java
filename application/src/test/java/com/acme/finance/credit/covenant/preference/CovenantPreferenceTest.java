package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantPreferenceTest {
    @Test
    void startsInRequested() {
        CovenantPreference item = CovenantPreferences.newCovenantPreference("code-791", "label-816");
        assertEquals(CovenantPreferenceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        CovenantPreference item = CovenantPreferences.newCovenantPreference("code-791", "label-816");
        try {
            item.moveTo(CovenantPreferenceStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantPreferenceStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CovenantPreference item = CovenantPreferences.newCovenantPreference("code-791", "label-816");
        item.setStatus(CovenantPreferenceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantPreferenceStatus.REQUESTED), "move");
    }
}
