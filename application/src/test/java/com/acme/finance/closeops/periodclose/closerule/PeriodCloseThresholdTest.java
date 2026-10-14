package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseThresholdTest {
    @Test
    void startsInOpen() {
        PeriodCloseThreshold item = PeriodCloseThresholds.newPeriodCloseThreshold("code-502", "title-339");
        assertEquals(PeriodCloseThresholdStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PeriodCloseThreshold item = PeriodCloseThresholds.newPeriodCloseThreshold("code-502", "title-339");
        try {
            item.moveTo(PeriodCloseThresholdStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseThresholdStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PeriodCloseThreshold item = PeriodCloseThresholds.newPeriodCloseThreshold("code-502", "title-339");
        item.setStatus(PeriodCloseThresholdStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseThresholdStatus.OPEN), "move");
    }
}
