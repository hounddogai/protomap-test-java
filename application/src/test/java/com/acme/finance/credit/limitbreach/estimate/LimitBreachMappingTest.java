package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachMappingTest {
    @Test
    void startsInNew() {
        LimitBreachMapping item = LimitBreachMappings.newLimitBreachMapping("code-723", "name-287");
        assertEquals(LimitBreachMappingStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LimitBreachMapping item = LimitBreachMappings.newLimitBreachMapping("code-723", "name-287");
        try {
            item.moveTo(LimitBreachMappingStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachMappingStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LimitBreachMapping item = LimitBreachMappings.newLimitBreachMapping("code-723", "name-287");
        item.setStatus(LimitBreachMappingStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachMappingStatus.NEW), "move");
    }
}
