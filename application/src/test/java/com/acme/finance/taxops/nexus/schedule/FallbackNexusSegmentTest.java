package com.acme.finance.taxops.nexus.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackNexusSegmentTest {
    @Test
    void startsInOpen() {
        FallbackNexusSegment item = FallbackNexusSegments.newFallbackNexusSegment("code-899", "name-970");
        assertEquals(FallbackNexusSegmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        FallbackNexusSegment item = FallbackNexusSegments.newFallbackNexusSegment("code-899", "name-970");
        try {
            item.moveTo(FallbackNexusSegmentStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackNexusSegmentStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackNexusSegment item = FallbackNexusSegments.newFallbackNexusSegment("code-899", "name-970");
        item.setStatus(FallbackNexusSegmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackNexusSegmentStatus.OPEN), "move");
    }
}
