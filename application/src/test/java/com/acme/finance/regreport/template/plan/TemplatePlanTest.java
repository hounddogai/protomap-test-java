package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplatePlanTest {
    @Test
    void startsInProposed() {
        TemplatePlan item = TemplatePlans.newTemplatePlan("code-897", "title-650");
        assertEquals(TemplatePlanStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        TemplatePlan item = TemplatePlans.newTemplatePlan("code-897", "title-650");
        try {
            item.moveTo(TemplatePlanStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplatePlanStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TemplatePlan item = TemplatePlans.newTemplatePlan("code-897", "title-650");
        item.setStatus(TemplatePlanStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplatePlanStatus.PROPOSED), "move");
    }
}
