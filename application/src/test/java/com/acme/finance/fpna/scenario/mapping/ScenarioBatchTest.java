package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioBatchTest {
    @Test
    void startsInProposed() {
        ScenarioBatch item = ScenarioBatches.newScenarioBatch("code-109", "label-268");
        assertEquals(ScenarioBatchStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ScenarioBatch item = ScenarioBatches.newScenarioBatch("code-109", "label-268");
        try {
            item.moveTo(ScenarioBatchStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioBatchStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScenarioBatch item = ScenarioBatches.newScenarioBatch("code-109", "label-268");
        item.setStatus(ScenarioBatchStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioBatchStatus.PROPOSED), "move");
    }
}
