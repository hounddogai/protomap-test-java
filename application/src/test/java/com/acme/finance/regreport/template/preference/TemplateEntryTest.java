package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateEntryTest {
    @Test
    void startsInRequested() {
        TemplateEntry item = TemplateEntries.newTemplateEntry("code-617", "label-870");
        assertEquals(TemplateEntryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        TemplateEntry item = TemplateEntries.newTemplateEntry("code-617", "label-870");
        try {
            item.moveTo(TemplateEntryStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateEntryStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TemplateEntry item = TemplateEntries.newTemplateEntry("code-617", "label-870");
        item.setStatus(TemplateEntryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateEntryStatus.REQUESTED), "move");
    }
}
