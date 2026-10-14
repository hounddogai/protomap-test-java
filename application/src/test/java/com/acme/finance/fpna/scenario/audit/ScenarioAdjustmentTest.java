package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioAdjustmentTest {
    @Test
    void startsInDraft() {
        ScenarioAdjustment item = ScenarioAdjustments.newScenarioAdjustment("code-746", "title-951");
        assertEquals(ScenarioAdjustmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ScenarioAdjustment item = ScenarioAdjustments.newScenarioAdjustment("code-746", "title-951");
        try {
            item.moveTo(ScenarioAdjustmentStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioAdjustmentStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ScenarioAdjustment item = ScenarioAdjustments.newScenarioAdjustment("code-746", "title-951");
        item.setStatus(ScenarioAdjustmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioAdjustmentStatus.DRAFT), "move");
    }
}
