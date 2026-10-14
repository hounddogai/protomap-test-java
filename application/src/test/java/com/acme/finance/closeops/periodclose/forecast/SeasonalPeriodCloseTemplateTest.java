package com.acme.finance.closeops.periodclose.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPeriodCloseTemplateTest {
    @Test
    void startsInProposed() {
        SeasonalPeriodCloseTemplate item = SeasonalPeriodCloseTemplates.newSeasonalPeriodCloseTemplate("code-406", "title-261");
        assertEquals(SeasonalPeriodCloseTemplateStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        SeasonalPeriodCloseTemplate item = SeasonalPeriodCloseTemplates.newSeasonalPeriodCloseTemplate("code-406", "title-261");
        try {
            item.moveTo(SeasonalPeriodCloseTemplateStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalPeriodCloseTemplateStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SeasonalPeriodCloseTemplate item = SeasonalPeriodCloseTemplates.newSeasonalPeriodCloseTemplate("code-406", "title-261");
        item.setStatus(SeasonalPeriodCloseTemplateStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalPeriodCloseTemplateStatus.PROPOSED), "move");
    }
}
