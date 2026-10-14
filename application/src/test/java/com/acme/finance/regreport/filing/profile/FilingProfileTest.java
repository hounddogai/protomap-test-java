package com.acme.finance.regreport.filing.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingProfileTest {
    @Test
    void startsInRequested() {
        FilingProfile item = FilingProfiles.newFilingProfile("code-139", "name-969");
        assertEquals(FilingProfileStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        FilingProfile item = FilingProfiles.newFilingProfile("code-139", "name-969");
        try {
            item.moveTo(FilingProfileStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingProfileStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FilingProfile item = FilingProfiles.newFilingProfile("code-139", "name-969");
        item.setStatus(FilingProfileStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingProfileStatus.REQUESTED), "move");
    }
}
