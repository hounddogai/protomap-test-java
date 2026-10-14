package com.acme.finance.regreport.template.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateWindowTest {
    @Test
    void startsInPlanned() {
        TemplateWindow item = TemplateWindows.newTemplateWindow("code-543", "label-889");
        assertEquals(TemplateWindowStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        TemplateWindow item = TemplateWindows.newTemplateWindow("code-543", "label-889");
        try {
            item.moveTo(TemplateWindowStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateWindowStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TemplateWindow item = TemplateWindows.newTemplateWindow("code-543", "label-889");
        item.setStatus(TemplateWindowStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateWindowStatus.PLANNED), "move");
    }
}
