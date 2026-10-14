package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateSlotTest {
    @Test
    void startsInNew() {
        TemplateSlot item = TemplateSlots.newTemplateSlot("code-509", "title-562");
        assertEquals(TemplateSlotStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        TemplateSlot item = TemplateSlots.newTemplateSlot("code-509", "title-562");
        try {
            item.moveTo(TemplateSlotStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateSlotStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TemplateSlot item = TemplateSlots.newTemplateSlot("code-509", "title-562");
        item.setStatus(TemplateSlotStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateSlotStatus.NEW), "move");
    }
}
