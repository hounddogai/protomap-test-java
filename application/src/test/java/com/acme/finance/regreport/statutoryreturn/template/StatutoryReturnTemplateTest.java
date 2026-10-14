package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnTemplateTest {
    @Test
    void startsInOpen() {
        StatutoryReturnTemplate item = StatutoryReturnTemplates.newStatutoryReturnTemplate("code-815", "title-976");
        assertEquals(StatutoryReturnTemplateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        StatutoryReturnTemplate item = StatutoryReturnTemplates.newStatutoryReturnTemplate("code-815", "title-976");
        try {
            item.moveTo(StatutoryReturnTemplateStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnTemplateStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StatutoryReturnTemplate item = StatutoryReturnTemplates.newStatutoryReturnTemplate("code-815", "title-976");
        item.setStatus(StatutoryReturnTemplateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnTemplateStatus.OPEN), "move");
    }
}
