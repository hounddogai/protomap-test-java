package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalContractSegmentTest {
    @Test
    void startsInPlanned() {
        SeasonalContractSegment item = SeasonalContractSegments.newSeasonalContractSegment("code-633", "label-596");
        assertEquals(SeasonalContractSegmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        SeasonalContractSegment item = SeasonalContractSegments.newSeasonalContractSegment("code-633", "label-596");
        try {
            item.moveTo(SeasonalContractSegmentStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalContractSegmentStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SeasonalContractSegment item = SeasonalContractSegments.newSeasonalContractSegment("code-633", "label-596");
        item.setStatus(SeasonalContractSegmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalContractSegmentStatus.PLANNED), "move");
    }
}
