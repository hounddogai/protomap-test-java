package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodClosePreferenceTest {
    @Test
    void startsInOpen() {
        PeriodClosePreference item = PeriodClosePreferences.newPeriodClosePreference("code-333", "label-699");
        assertEquals(PeriodClosePreferenceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PeriodClosePreference item = PeriodClosePreferences.newPeriodClosePreference("code-333", "label-699");
        try {
            item.moveTo(PeriodClosePreferenceStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodClosePreferenceStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PeriodClosePreference item = PeriodClosePreferences.newPeriodClosePreference("code-333", "label-699");
        item.setStatus(PeriodClosePreferenceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodClosePreferenceStatus.OPEN), "move");
    }
}
