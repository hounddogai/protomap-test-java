package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryLimitBreachSegmentTest {
    @Test
    void startsInCreated() {
        PrimaryLimitBreachSegment item = PrimaryLimitBreachSegments.newPrimaryLimitBreachSegment("code-2", "name-567");
        assertEquals(PrimaryLimitBreachSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PrimaryLimitBreachSegment item = PrimaryLimitBreachSegments.newPrimaryLimitBreachSegment("code-2", "name-567");
        try {
            item.moveTo(PrimaryLimitBreachSegmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryLimitBreachSegmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PrimaryLimitBreachSegment item = PrimaryLimitBreachSegments.newPrimaryLimitBreachSegment("code-2", "name-567");
        item.setStatus(PrimaryLimitBreachSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryLimitBreachSegmentStatus.CREATED), "move");
    }
}
