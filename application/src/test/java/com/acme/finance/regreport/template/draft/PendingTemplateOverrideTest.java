package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTemplateOverrideTest {
    @Test
    void startsInCreated() {
        PendingTemplateOverride item = PendingTemplateOverrides.newPendingTemplateOverride("code-931", "title-403");
        assertEquals(PendingTemplateOverrideStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PendingTemplateOverride item = PendingTemplateOverrides.newPendingTemplateOverride("code-931", "title-403");
        try {
            item.moveTo(PendingTemplateOverrideStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingTemplateOverrideStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PendingTemplateOverride item = PendingTemplateOverrides.newPendingTemplateOverride("code-931", "title-403");
        item.setStatus(PendingTemplateOverrideStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingTemplateOverrideStatus.CREATED), "move");
    }
}
