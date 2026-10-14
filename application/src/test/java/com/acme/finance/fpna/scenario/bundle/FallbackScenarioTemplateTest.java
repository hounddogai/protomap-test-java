package com.acme.finance.fpna.scenario.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackScenarioTemplateTest {
    @Test
    void startsInNew() {
        FallbackScenarioTemplate item = FallbackScenarioTemplates.newFallbackScenarioTemplate("code-966", "title-180");
        assertEquals(FallbackScenarioTemplateStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        FallbackScenarioTemplate item = FallbackScenarioTemplates.newFallbackScenarioTemplate("code-966", "title-180");
        try {
            item.moveTo(FallbackScenarioTemplateStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackScenarioTemplateStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FallbackScenarioTemplate item = FallbackScenarioTemplates.newFallbackScenarioTemplate("code-966", "title-180");
        item.setStatus(FallbackScenarioTemplateStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackScenarioTemplateStatus.NEW), "move");
    }
}
