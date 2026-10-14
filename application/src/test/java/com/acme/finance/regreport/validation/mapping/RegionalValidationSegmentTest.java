package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalValidationSegmentTest {
    @Test
    void startsInDraft() {
        RegionalValidationSegment item = RegionalValidationSegments.newRegionalValidationSegment("code-114", "name-501");
        assertEquals(RegionalValidationSegmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RegionalValidationSegment item = RegionalValidationSegments.newRegionalValidationSegment("code-114", "name-501");
        try {
            item.moveTo(RegionalValidationSegmentStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalValidationSegmentStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalValidationSegment item = RegionalValidationSegments.newRegionalValidationSegment("code-114", "name-501");
        item.setStatus(RegionalValidationSegmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalValidationSegmentStatus.DRAFT), "move");
    }
}
