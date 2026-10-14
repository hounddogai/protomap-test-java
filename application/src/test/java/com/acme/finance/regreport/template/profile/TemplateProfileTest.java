package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateProfileTest {
    @Test
    void startsInPlanned() {
        TemplateProfile item = TemplateProfiles.newTemplateProfile("code-799", "title-751");
        assertEquals(TemplateProfileStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        TemplateProfile item = TemplateProfiles.newTemplateProfile("code-799", "title-751");
        try {
            item.moveTo(TemplateProfileStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateProfileStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TemplateProfile item = TemplateProfiles.newTemplateProfile("code-799", "title-751");
        item.setStatus(TemplateProfileStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateProfileStatus.PLANNED), "move");
    }
}
