package com.acme.finance.regreport.validation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredValidationSegmentTest {
    @Test
    void startsInProposed() {
        TieredValidationSegment item = TieredValidationSegments.newTieredValidationSegment("code-805", "name-592");
        assertEquals(TieredValidationSegmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        TieredValidationSegment item = TieredValidationSegments.newTieredValidationSegment("code-805", "name-592");
        try {
            item.moveTo(TieredValidationSegmentStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredValidationSegmentStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TieredValidationSegment item = TieredValidationSegments.newTieredValidationSegment("code-805", "name-592");
        item.setStatus(TieredValidationSegmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredValidationSegmentStatus.PROPOSED), "move");
    }
}
