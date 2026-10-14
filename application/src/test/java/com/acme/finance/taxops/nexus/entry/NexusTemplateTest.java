package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusTemplateTest {
    @Test
    void startsInDraft() {
        NexusTemplate item = NexusTemplates.newNexusTemplate("code-598", "name-930");
        assertEquals(NexusTemplateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        NexusTemplate item = NexusTemplates.newNexusTemplate("code-598", "name-930");
        try {
            item.moveTo(NexusTemplateStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusTemplateStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        NexusTemplate item = NexusTemplates.newNexusTemplate("code-598", "name-930");
        item.setStatus(NexusTemplateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusTemplateStatus.DRAFT), "move");
    }
}
