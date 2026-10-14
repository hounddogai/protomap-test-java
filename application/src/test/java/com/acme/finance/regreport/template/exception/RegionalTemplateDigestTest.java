package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTemplateDigestTest {
    @Test
    void startsInDraft() {
        RegionalTemplateDigest item = RegionalTemplateDigests.newRegionalTemplateDigest("code-741", "title-531");
        assertEquals(RegionalTemplateDigestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RegionalTemplateDigest item = RegionalTemplateDigests.newRegionalTemplateDigest("code-741", "title-531");
        try {
            item.moveTo(RegionalTemplateDigestStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalTemplateDigestStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalTemplateDigest item = RegionalTemplateDigests.newRegionalTemplateDigest("code-741", "title-531");
        item.setStatus(RegionalTemplateDigestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalTemplateDigestStatus.DRAFT), "move");
    }
}
