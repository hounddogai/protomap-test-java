package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackTemplateManifestTest {
    @Test
    void startsInProposed() {
        FallbackTemplateManifest item = FallbackTemplateManifests.newFallbackTemplateManifest("code-561", "label-775");
        assertEquals(FallbackTemplateManifestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FallbackTemplateManifest item = FallbackTemplateManifests.newFallbackTemplateManifest("code-561", "label-775");
        try {
            item.moveTo(FallbackTemplateManifestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackTemplateManifestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackTemplateManifest item = FallbackTemplateManifests.newFallbackTemplateManifest("code-561", "label-775");
        item.setStatus(FallbackTemplateManifestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackTemplateManifestStatus.PROPOSED), "move");
    }
}
