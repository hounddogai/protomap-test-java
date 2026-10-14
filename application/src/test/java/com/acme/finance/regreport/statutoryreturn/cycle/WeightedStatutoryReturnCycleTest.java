package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedStatutoryReturnCycleTest {
    @Test
    void startsInPlanned() {
        WeightedStatutoryReturnCycle item = WeightedStatutoryReturnCycles.newWeightedStatutoryReturnCycle("code-975", "label-318");
        assertEquals(WeightedStatutoryReturnCycleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        WeightedStatutoryReturnCycle item = WeightedStatutoryReturnCycles.newWeightedStatutoryReturnCycle("code-975", "label-318");
        try {
            item.moveTo(WeightedStatutoryReturnCycleStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedStatutoryReturnCycleStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WeightedStatutoryReturnCycle item = WeightedStatutoryReturnCycles.newWeightedStatutoryReturnCycle("code-975", "label-318");
        item.setStatus(WeightedStatutoryReturnCycleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedStatutoryReturnCycleStatus.PLANNED), "move");
    }
}
