package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionTemplateTest {
    @Test
    void startsInOpen() {
        PlanVersionTemplate item = PlanVersionTemplates.newPlanVersionTemplate("code-838", "title-134");
        assertEquals(PlanVersionTemplateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PlanVersionTemplate item = PlanVersionTemplates.newPlanVersionTemplate("code-838", "title-134");
        try {
            item.moveTo(PlanVersionTemplateStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionTemplateStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PlanVersionTemplate item = PlanVersionTemplates.newPlanVersionTemplate("code-838", "title-134");
        item.setStatus(PlanVersionTemplateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionTemplateStatus.OPEN), "move");
    }
}
