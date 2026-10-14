package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioSlotTest {
    @Test
    void startsInDraft() {
        ScenarioSlot item = ScenarioSlots.newScenarioSlot("code-274", "name-155");
        assertEquals(ScenarioSlotStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        ScenarioSlot item = ScenarioSlots.newScenarioSlot("code-274", "name-155");
        try {
            item.moveTo(ScenarioSlotStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioSlotStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ScenarioSlot item = ScenarioSlots.newScenarioSlot("code-274", "name-155");
        item.setStatus(ScenarioSlotStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioSlotStatus.DRAFT), "move");
    }
}
