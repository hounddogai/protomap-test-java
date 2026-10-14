package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceSegmentTest {
    @Test
    void startsInOpen() {
        StandalonePriceSegment item = StandalonePriceSegments.newStandalonePriceSegment("code-630", "name-444");
        assertEquals(StandalonePriceSegmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        StandalonePriceSegment item = StandalonePriceSegments.newStandalonePriceSegment("code-630", "name-444");
        try {
            item.moveTo(StandalonePriceSegmentStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceSegmentStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StandalonePriceSegment item = StandalonePriceSegments.newStandalonePriceSegment("code-630", "name-444");
        item.setStatus(StandalonePriceSegmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceSegmentStatus.OPEN), "move");
    }
}
