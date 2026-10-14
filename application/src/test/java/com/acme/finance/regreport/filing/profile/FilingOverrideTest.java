package com.acme.finance.regreport.filing.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingOverrideTest {
    @Test
    void startsInRequested() {
        FilingOverride item = FilingOverrides.newFilingOverride("code-667", "name-382");
        assertEquals(FilingOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        FilingOverride item = FilingOverrides.newFilingOverride("code-667", "name-382");
        try {
            item.moveTo(FilingOverrideStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingOverrideStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FilingOverride item = FilingOverrides.newFilingOverride("code-667", "name-382");
        item.setStatus(FilingOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingOverrideStatus.REQUESTED), "move");
    }
}
