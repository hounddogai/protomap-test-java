package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalScenarioRollupTest {
    @Test
    void startsInProposed() {
        GlobalScenarioRollup item = GlobalScenarioRollups.newGlobalScenarioRollup("code-996", "name-287");
        assertEquals(GlobalScenarioRollupStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        GlobalScenarioRollup item = GlobalScenarioRollups.newGlobalScenarioRollup("code-996", "name-287");
        try {
            item.moveTo(GlobalScenarioRollupStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalScenarioRollupStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalScenarioRollup item = GlobalScenarioRollups.newGlobalScenarioRollup("code-996", "name-287");
        item.setStatus(GlobalScenarioRollupStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalScenarioRollupStatus.PROPOSED), "move");
    }
}
