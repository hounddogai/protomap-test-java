package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingSlotTest {
    @Test
    void startsInIdle() {
        RatingSlot item = RatingSlots.newRatingSlot("code-590", "name-968");
        assertEquals(RatingSlotStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        RatingSlot item = RatingSlots.newRatingSlot("code-590", "name-968");
        try {
            item.moveTo(RatingSlotStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingSlotStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RatingSlot item = RatingSlots.newRatingSlot("code-590", "name-968");
        item.setStatus(RatingSlotStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingSlotStatus.IDLE), "move");
    }
}
