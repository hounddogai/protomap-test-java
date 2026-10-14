package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateDraftTest {
    @Test
    void startsInRequested() {
        TemplateDraft item = TemplateDrafts.newTemplateDraft("code-684", "title-544");
        assertEquals(TemplateDraftStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        TemplateDraft item = TemplateDrafts.newTemplateDraft("code-684", "title-544");
        try {
            item.moveTo(TemplateDraftStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateDraftStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TemplateDraft item = TemplateDrafts.newTemplateDraft("code-684", "title-544");
        item.setStatus(TemplateDraftStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateDraftStatus.REQUESTED), "move");
    }
}
