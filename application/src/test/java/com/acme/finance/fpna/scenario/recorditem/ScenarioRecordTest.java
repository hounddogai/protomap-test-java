package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioRecordTest {
    @Test
    void startsInNew() {
        ScenarioRecord item = ScenarioRecords.newScenarioRecord("code-387", "name-418");
        assertEquals(ScenarioRecordStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        ScenarioRecord item = ScenarioRecords.newScenarioRecord("code-387", "name-418");
        try {
            item.moveTo(ScenarioRecordStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioRecordStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScenarioRecord item = ScenarioRecords.newScenarioRecord("code-387", "name-418");
        item.setStatus(ScenarioRecordStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioRecordStatus.NEW), "move");
    }
}
