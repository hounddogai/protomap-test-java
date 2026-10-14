package com.acme.finance.fpna.scenario.scenariotemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledScenarioTemplateTest {
    @Test
    void startsInPlanned() {
        ScheduledScenarioTemplate item = ScheduledScenarioTemplates.newScheduledScenarioTemplate("code-153", "name-877");
        assertEquals(ScheduledScenarioTemplateStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ScheduledScenarioTemplate item = ScheduledScenarioTemplates.newScheduledScenarioTemplate("code-153", "name-877");
        try {
            item.moveTo(ScheduledScenarioTemplateStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledScenarioTemplateStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduledScenarioTemplate item = ScheduledScenarioTemplates.newScheduledScenarioTemplate("code-153", "name-877");
        item.setStatus(ScheduledScenarioTemplateStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledScenarioTemplateStatus.PLANNED), "move");
    }
}
