package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleTierTest {
    @Test
    void startsInPlanned() {
        ScheduleTier item = ScheduleTiers.newScheduleTier("code-135", "name-422");
        assertEquals(ScheduleTierStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        ScheduleTier item = ScheduleTiers.newScheduleTier("code-135", "name-422");
        try {
            item.moveTo(ScheduleTierStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleTierStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduleTier item = ScheduleTiers.newScheduleTier("code-135", "name-422");
        item.setStatus(ScheduleTierStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleTierStatus.PLANNED), "move");
    }
}
