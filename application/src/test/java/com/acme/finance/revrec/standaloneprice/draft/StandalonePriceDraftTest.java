package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceDraftTest {
    @Test
    void startsInRequested() {
        StandalonePriceDraft item = StandalonePriceDrafts.newStandalonePriceDraft("code-655", "title-529");
        assertEquals(StandalonePriceDraftStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        StandalonePriceDraft item = StandalonePriceDrafts.newStandalonePriceDraft("code-655", "title-529");
        try {
            item.moveTo(StandalonePriceDraftStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceDraftStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StandalonePriceDraft item = StandalonePriceDrafts.newStandalonePriceDraft("code-655", "title-529");
        item.setStatus(StandalonePriceDraftStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceDraftStatus.REQUESTED), "move");
    }
}
