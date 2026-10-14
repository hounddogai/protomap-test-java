package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientContractSegmentTest {
    @Test
    void startsInPlanned() {
        LenientContractSegment item = LenientContractSegments.newLenientContractSegment("code-576", "title-653");
        assertEquals(LenientContractSegmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        LenientContractSegment item = LenientContractSegments.newLenientContractSegment("code-576", "title-653");
        try {
            item.moveTo(LenientContractSegmentStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientContractSegmentStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LenientContractSegment item = LenientContractSegments.newLenientContractSegment("code-576", "title-653");
        item.setStatus(LenientContractSegmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientContractSegmentStatus.PLANNED), "move");
    }
}
