package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedScenarioCycleTest {
    @Test
    void startsInDraft() {
        WeightedScenarioCycle item = WeightedScenarioCycles.newWeightedScenarioCycle("code-610", "label-177");
        assertEquals(WeightedScenarioCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        WeightedScenarioCycle item = WeightedScenarioCycles.newWeightedScenarioCycle("code-610", "label-177");
        try {
            item.moveTo(WeightedScenarioCycleStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedScenarioCycleStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedScenarioCycle item = WeightedScenarioCycles.newWeightedScenarioCycle("code-610", "label-177");
        item.setStatus(WeightedScenarioCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedScenarioCycleStatus.DRAFT), "move");
    }
}
