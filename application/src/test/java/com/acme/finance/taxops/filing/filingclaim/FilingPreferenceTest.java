package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingPreferenceTest {
    @Test
    void startsInRequested() {
        FilingPreference item = FilingPreferences.newFilingPreference("code-473", "name-203");
        assertEquals(FilingPreferenceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        FilingPreference item = FilingPreferences.newFilingPreference("code-473", "name-203");
        try {
            item.moveTo(FilingPreferenceStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingPreferenceStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FilingPreference item = FilingPreferences.newFilingPreference("code-473", "name-203");
        item.setStatus(FilingPreferenceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingPreferenceStatus.REQUESTED), "move");
    }
}
