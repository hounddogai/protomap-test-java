package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledTemplateManifestTest {
    @Test
    void startsInNew() {
        ScheduledTemplateManifest item = ScheduledTemplateManifests.newScheduledTemplateManifest("code-486", "title-116");
        assertEquals(ScheduledTemplateManifestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ScheduledTemplateManifest item = ScheduledTemplateManifests.newScheduledTemplateManifest("code-486", "title-116");
        try {
            item.moveTo(ScheduledTemplateManifestStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledTemplateManifestStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScheduledTemplateManifest item = ScheduledTemplateManifests.newScheduledTemplateManifest("code-486", "title-116");
        item.setStatus(ScheduledTemplateManifestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledTemplateManifestStatus.NEW), "move");
    }
}
