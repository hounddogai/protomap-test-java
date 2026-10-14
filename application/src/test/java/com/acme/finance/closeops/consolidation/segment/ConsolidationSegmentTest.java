package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationSegmentTest {
    @Test
    void startsInCreated() {
        ConsolidationSegment item = ConsolidationSegments.newConsolidationSegment("code-400", "name-27");
        assertEquals(ConsolidationSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ConsolidationSegment item = ConsolidationSegments.newConsolidationSegment("code-400", "name-27");
        try {
            item.moveTo(ConsolidationSegmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationSegmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ConsolidationSegment item = ConsolidationSegments.newConsolidationSegment("code-400", "name-27");
        item.setStatus(ConsolidationSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationSegmentStatus.CREATED), "move");
    }
}
