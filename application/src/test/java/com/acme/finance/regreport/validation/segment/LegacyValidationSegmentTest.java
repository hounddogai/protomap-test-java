package com.acme.finance.regreport.validation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyValidationSegmentTest {
    @Test
    void startsInProposed() {
        LegacyValidationSegment item = LegacyValidationSegments.newLegacyValidationSegment("code-908", "name-91");
        assertEquals(LegacyValidationSegmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LegacyValidationSegment item = LegacyValidationSegments.newLegacyValidationSegment("code-908", "name-91");
        try {
            item.moveTo(LegacyValidationSegmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyValidationSegmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LegacyValidationSegment item = LegacyValidationSegments.newLegacyValidationSegment("code-908", "name-91");
        item.setStatus(LegacyValidationSegmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyValidationSegmentStatus.PROPOSED), "move");
    }
}
