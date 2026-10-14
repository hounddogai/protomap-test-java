package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingHeadcountPlanTemplateTest {
    @Test
    void startsInProposed() {
        RollingHeadcountPlanTemplate item = RollingHeadcountPlanTemplates.newRollingHeadcountPlanTemplate("code-176", "title-532");
        assertEquals(RollingHeadcountPlanTemplateStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RollingHeadcountPlanTemplate item = RollingHeadcountPlanTemplates.newRollingHeadcountPlanTemplate("code-176", "title-532");
        try {
            item.moveTo(RollingHeadcountPlanTemplateStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingHeadcountPlanTemplateStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RollingHeadcountPlanTemplate item = RollingHeadcountPlanTemplates.newRollingHeadcountPlanTemplate("code-176", "title-532");
        item.setStatus(RollingHeadcountPlanTemplateStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingHeadcountPlanTemplateStatus.PROPOSED), "move");
    }
}
