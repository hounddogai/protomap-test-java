package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceEntryTest {
    @Test
    void startsInOpen() {
        VarianceEntry item = VarianceEntries.newVarianceEntry("code-768", "name-957");
        assertEquals(VarianceEntryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        VarianceEntry item = VarianceEntries.newVarianceEntry("code-768", "name-957");
        try {
            item.moveTo(VarianceEntryStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceEntryStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        VarianceEntry item = VarianceEntries.newVarianceEntry("code-768", "name-957");
        item.setStatus(VarianceEntryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceEntryStatus.OPEN), "move");
    }
}
