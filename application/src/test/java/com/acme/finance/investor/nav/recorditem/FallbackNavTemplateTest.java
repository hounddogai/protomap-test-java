package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackNavTemplateTest {
    @Test
    void startsInNew() {
        FallbackNavTemplate item = FallbackNavTemplates.newFallbackNavTemplate("code-85", "title-362");
        assertEquals(FallbackNavTemplateStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        FallbackNavTemplate item = FallbackNavTemplates.newFallbackNavTemplate("code-85", "title-362");
        try {
            item.moveTo(FallbackNavTemplateStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackNavTemplateStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FallbackNavTemplate item = FallbackNavTemplates.newFallbackNavTemplate("code-85", "title-362");
        item.setStatus(FallbackNavTemplateStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackNavTemplateStatus.NEW), "move");
    }
}
