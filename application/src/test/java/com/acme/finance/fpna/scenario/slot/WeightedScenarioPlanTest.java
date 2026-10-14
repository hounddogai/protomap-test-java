package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedScenarioPlanTest {
    @Test
    void startsInNew() {
        WeightedScenarioPlan item = WeightedScenarioPlans.newWeightedScenarioPlan("code-539", "title-247");
        assertEquals(WeightedScenarioPlanStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        WeightedScenarioPlan item = WeightedScenarioPlans.newWeightedScenarioPlan("code-539", "title-247");
        try {
            item.moveTo(WeightedScenarioPlanStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedScenarioPlanStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedScenarioPlan item = WeightedScenarioPlans.newWeightedScenarioPlan("code-539", "title-247");
        item.setStatus(WeightedScenarioPlanStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedScenarioPlanStatus.NEW), "move");
    }
}
