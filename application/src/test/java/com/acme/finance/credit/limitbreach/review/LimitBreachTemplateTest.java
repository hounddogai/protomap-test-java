package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachTemplateTest {
    @Test
    void startsInDraft() {
        LimitBreachTemplate item = LimitBreachTemplates.newLimitBreachTemplate("code-704", "label-567");
        assertEquals(LimitBreachTemplateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        LimitBreachTemplate item = LimitBreachTemplates.newLimitBreachTemplate("code-704", "label-567");
        try {
            item.moveTo(LimitBreachTemplateStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachTemplateStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LimitBreachTemplate item = LimitBreachTemplates.newLimitBreachTemplate("code-704", "label-567");
        item.setStatus(LimitBreachTemplateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachTemplateStatus.DRAFT), "move");
    }
}
