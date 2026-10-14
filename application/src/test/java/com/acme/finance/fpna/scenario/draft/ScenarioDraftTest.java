package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioDraftTest {
    @Test
    void startsInPlanned() {
        ScenarioDraft item = ScenarioDrafts.newScenarioDraft("code-370", "label-933");
        assertEquals(ScenarioDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ScenarioDraft item = ScenarioDrafts.newScenarioDraft("code-370", "label-933");
        try {
            item.moveTo(ScenarioDraftStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioDraftStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScenarioDraft item = ScenarioDrafts.newScenarioDraft("code-370", "label-933");
        item.setStatus(ScenarioDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioDraftStatus.PLANNED), "move");
    }
}
