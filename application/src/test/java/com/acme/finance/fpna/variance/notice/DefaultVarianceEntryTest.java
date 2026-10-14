package com.acme.finance.fpna.variance.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultVarianceEntryTest {
    @Test
    void startsInRequested() {
        DefaultVarianceEntry item = DefaultVarianceEntries.newDefaultVarianceEntry("code-814", "title-780");
        assertEquals(DefaultVarianceEntryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        DefaultVarianceEntry item = DefaultVarianceEntries.newDefaultVarianceEntry("code-814", "title-780");
        try {
            item.moveTo(DefaultVarianceEntryStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultVarianceEntryStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        DefaultVarianceEntry item = DefaultVarianceEntries.newDefaultVarianceEntry("code-814", "title-780");
        item.setStatus(DefaultVarianceEntryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultVarianceEntryStatus.REQUESTED), "move");
    }
}
