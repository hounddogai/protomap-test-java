package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveContractSegmentTest {
    @Test
    void startsInRequested() {
        AdaptiveContractSegment item = AdaptiveContractSegments.newAdaptiveContractSegment("code-91", "label-628");
        assertEquals(AdaptiveContractSegmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AdaptiveContractSegment item = AdaptiveContractSegments.newAdaptiveContractSegment("code-91", "label-628");
        try {
            item.moveTo(AdaptiveContractSegmentStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveContractSegmentStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AdaptiveContractSegment item = AdaptiveContractSegments.newAdaptiveContractSegment("code-91", "label-628");
        item.setStatus(AdaptiveContractSegmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveContractSegmentStatus.REQUESTED), "move");
    }
}
