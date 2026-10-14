package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTemplateDraftTest {
    @Test
    void startsInCreated() {
        PendingTemplateDraft item = PendingTemplateDrafts.newPendingTemplateDraft("code-661", "title-999");
        assertEquals(PendingTemplateDraftStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PendingTemplateDraft item = PendingTemplateDrafts.newPendingTemplateDraft("code-661", "title-999");
        try {
            item.moveTo(PendingTemplateDraftStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingTemplateDraftStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PendingTemplateDraft item = PendingTemplateDrafts.newPendingTemplateDraft("code-661", "title-999");
        item.setStatus(PendingTemplateDraftStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingTemplateDraftStatus.CREATED), "move");
    }
}
