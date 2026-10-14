package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalLimitBreachSegmentTest {
    @Test
    void startsInCreated() {
        SeasonalLimitBreachSegment item = SeasonalLimitBreachSegments.newSeasonalLimitBreachSegment("code-672", "label-872");
        assertEquals(SeasonalLimitBreachSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        SeasonalLimitBreachSegment item = SeasonalLimitBreachSegments.newSeasonalLimitBreachSegment("code-672", "label-872");
        try {
            item.moveTo(SeasonalLimitBreachSegmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalLimitBreachSegmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SeasonalLimitBreachSegment item = SeasonalLimitBreachSegments.newSeasonalLimitBreachSegment("code-672", "label-872");
        item.setStatus(SeasonalLimitBreachSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalLimitBreachSegmentStatus.CREATED), "move");
    }
}
