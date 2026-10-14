package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceTemplateTest {
    @Test
    void startsInNew() {
        VarianceTemplate item = VarianceTemplates.newVarianceTemplate("code-827", "title-445");
        assertEquals(VarianceTemplateStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        VarianceTemplate item = VarianceTemplates.newVarianceTemplate("code-827", "title-445");
        try {
            item.moveTo(VarianceTemplateStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceTemplateStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        VarianceTemplate item = VarianceTemplates.newVarianceTemplate("code-827", "title-445");
        item.setStatus(VarianceTemplateStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceTemplateStatus.NEW), "move");
    }
}
