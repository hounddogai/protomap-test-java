package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedLimitBreachTemplateTest {
    @Test
    void startsInCreated() {
        CappedLimitBreachTemplate item = CappedLimitBreachTemplates.newCappedLimitBreachTemplate("code-344", "label-904");
        assertEquals(CappedLimitBreachTemplateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        CappedLimitBreachTemplate item = CappedLimitBreachTemplates.newCappedLimitBreachTemplate("code-344", "label-904");
        try {
            item.moveTo(CappedLimitBreachTemplateStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedLimitBreachTemplateStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CappedLimitBreachTemplate item = CappedLimitBreachTemplates.newCappedLimitBreachTemplate("code-344", "label-904");
        item.setStatus(CappedLimitBreachTemplateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedLimitBreachTemplateStatus.CREATED), "move");
    }
}
