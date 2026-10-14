package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateDigestTest {
    @Test
    void startsInPlanned() {
        TemplateDigest item = TemplateDigests.newTemplateDigest("code-294", "name-112");
        assertEquals(TemplateDigestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        TemplateDigest item = TemplateDigests.newTemplateDigest("code-294", "name-112");
        try {
            item.moveTo(TemplateDigestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateDigestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TemplateDigest item = TemplateDigests.newTemplateDigest("code-294", "name-112");
        item.setStatus(TemplateDigestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateDigestStatus.PLANNED), "move");
    }
}
