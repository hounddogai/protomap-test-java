package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateTierTest {
    @Test
    void startsInNew() {
        TemplateTier item = TemplateTiers.newTemplateTier("code-136", "label-581");
        assertEquals(TemplateTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        TemplateTier item = TemplateTiers.newTemplateTier("code-136", "label-581");
        try {
            item.moveTo(TemplateTierStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateTierStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TemplateTier item = TemplateTiers.newTemplateTier("code-136", "label-581");
        item.setStatus(TemplateTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateTierStatus.NEW), "move");
    }
}
