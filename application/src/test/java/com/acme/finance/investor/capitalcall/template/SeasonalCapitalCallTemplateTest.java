package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCapitalCallTemplateTest {
    @Test
    void startsInOpen() {
        SeasonalCapitalCallTemplate item = SeasonalCapitalCallTemplates.newSeasonalCapitalCallTemplate("code-630", "name-14");
        assertEquals(SeasonalCapitalCallTemplateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        SeasonalCapitalCallTemplate item = SeasonalCapitalCallTemplates.newSeasonalCapitalCallTemplate("code-630", "name-14");
        try {
            item.moveTo(SeasonalCapitalCallTemplateStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalCapitalCallTemplateStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SeasonalCapitalCallTemplate item = SeasonalCapitalCallTemplates.newSeasonalCapitalCallTemplate("code-630", "name-14");
        item.setStatus(SeasonalCapitalCallTemplateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalCapitalCallTemplateStatus.OPEN), "move");
    }
}
