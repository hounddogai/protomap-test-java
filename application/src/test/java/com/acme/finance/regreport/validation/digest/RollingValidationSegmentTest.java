package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingValidationSegmentTest {
    @Test
    void startsInDraft() {
        RollingValidationSegment item = RollingValidationSegments.newRollingValidationSegment("code-725", "label-144");
        assertEquals(RollingValidationSegmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RollingValidationSegment item = RollingValidationSegments.newRollingValidationSegment("code-725", "label-144");
        try {
            item.moveTo(RollingValidationSegmentStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingValidationSegmentStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RollingValidationSegment item = RollingValidationSegments.newRollingValidationSegment("code-725", "label-144");
        item.setStatus(RollingValidationSegmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingValidationSegmentStatus.DRAFT), "move");
    }
}
