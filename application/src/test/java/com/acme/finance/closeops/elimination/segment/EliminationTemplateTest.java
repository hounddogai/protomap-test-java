package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationTemplateTest {
    @Test
    void startsInProposed() {
        EliminationTemplate item = EliminationTemplates.newEliminationTemplate("code-675", "name-751");
        assertEquals(EliminationTemplateStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        EliminationTemplate item = EliminationTemplates.newEliminationTemplate("code-675", "name-751");
        try {
            item.moveTo(EliminationTemplateStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationTemplateStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        EliminationTemplate item = EliminationTemplates.newEliminationTemplate("code-675", "name-751");
        item.setStatus(EliminationTemplateStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationTemplateStatus.PROPOSED), "move");
    }
}
