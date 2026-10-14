package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseTemplateTest {
    @Test
    void startsInOpen() {
        PeriodCloseTemplate item = PeriodCloseTemplates.newPeriodCloseTemplate("code-885", "name-543");
        assertEquals(PeriodCloseTemplateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PeriodCloseTemplate item = PeriodCloseTemplates.newPeriodCloseTemplate("code-885", "name-543");
        try {
            item.moveTo(PeriodCloseTemplateStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseTemplateStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PeriodCloseTemplate item = PeriodCloseTemplates.newPeriodCloseTemplate("code-885", "name-543");
        item.setStatus(PeriodCloseTemplateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseTemplateStatus.OPEN), "move");
    }
}
