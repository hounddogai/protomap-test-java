package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingProfileTest {
    @Test
    void startsInNew() {
        FilingProfile item = FilingProfiles.newFilingProfile("code-977", "title-514");
        assertEquals(FilingProfileStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        FilingProfile item = FilingProfiles.newFilingProfile("code-977", "title-514");
        try {
            item.moveTo(FilingProfileStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingProfileStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FilingProfile item = FilingProfiles.newFilingProfile("code-977", "title-514");
        item.setStatus(FilingProfileStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingProfileStatus.NEW), "move");
    }
}
