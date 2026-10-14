package com.acme.finance.regreport.template.item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateManifestTest {
    @Test
    void startsInDraft() {
        TemplateManifest item = TemplateManifests.newTemplateManifest("code-760", "title-251");
        assertEquals(TemplateManifestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        TemplateManifest item = TemplateManifests.newTemplateManifest("code-760", "title-251");
        try {
            item.moveTo(TemplateManifestStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateManifestStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TemplateManifest item = TemplateManifests.newTemplateManifest("code-760", "title-251");
        item.setStatus(TemplateManifestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateManifestStatus.DRAFT), "move");
    }
}
