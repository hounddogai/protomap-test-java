package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioSnapshotTest {
    @Test
    void startsInProposed() {
        ScenarioSnapshot item = ScenarioSnapshots.newScenarioSnapshot("code-488", "label-659");
        assertEquals(ScenarioSnapshotStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ScenarioSnapshot item = ScenarioSnapshots.newScenarioSnapshot("code-488", "label-659");
        try {
            item.moveTo(ScenarioSnapshotStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioSnapshotStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScenarioSnapshot item = ScenarioSnapshots.newScenarioSnapshot("code-488", "label-659");
        item.setStatus(ScenarioSnapshotStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioSnapshotStatus.PROPOSED), "move");
    }
}
