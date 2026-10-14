package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateSlotTest {
    @Test
    void startsInOpen() {
        AdaptiveTemplateSlot item = AdaptiveTemplateSlots.newAdaptiveTemplateSlot("code-564", "name-366");
        assertEquals(AdaptiveTemplateSlotStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        AdaptiveTemplateSlot item = AdaptiveTemplateSlots.newAdaptiveTemplateSlot("code-564", "name-366");
        try {
            item.moveTo(AdaptiveTemplateSlotStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveTemplateSlotStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AdaptiveTemplateSlot item = AdaptiveTemplateSlots.newAdaptiveTemplateSlot("code-564", "name-366");
        item.setStatus(AdaptiveTemplateSlotStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveTemplateSlotStatus.OPEN), "move");
    }
}
