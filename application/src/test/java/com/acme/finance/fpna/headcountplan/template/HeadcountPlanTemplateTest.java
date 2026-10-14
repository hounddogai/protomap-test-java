package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanTemplateTest {
    @Test
    void startsInDraft() {
        HeadcountPlanTemplate item = HeadcountPlanTemplates.newHeadcountPlanTemplate("code-238", "name-589");
        assertEquals(HeadcountPlanTemplateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        HeadcountPlanTemplate item = HeadcountPlanTemplates.newHeadcountPlanTemplate("code-238", "name-589");
        try {
            item.moveTo(HeadcountPlanTemplateStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanTemplateStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        HeadcountPlanTemplate item = HeadcountPlanTemplates.newHeadcountPlanTemplate("code-238", "name-589");
        item.setStatus(HeadcountPlanTemplateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanTemplateStatus.DRAFT), "move");
    }
}
