package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavPreferenceTest {
    @Test
    void startsInOpen() {
        NavPreference item = NavPreferences.newNavPreference("code-128", "label-198");
        assertEquals(NavPreferenceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        NavPreference item = NavPreferences.newNavPreference("code-128", "label-198");
        try {
            item.moveTo(NavPreferenceStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavPreferenceStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        NavPreference item = NavPreferences.newNavPreference("code-128", "label-198");
        item.setStatus(NavPreferenceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavPreferenceStatus.OPEN), "move");
    }
}
