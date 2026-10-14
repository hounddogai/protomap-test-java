package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnMappingTest {
    @Test
    void startsInIdle() {
        StatutoryReturnMapping item = StatutoryReturnMappings.newStatutoryReturnMapping("code-370", "label-777");
        assertEquals(StatutoryReturnMappingStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        StatutoryReturnMapping item = StatutoryReturnMappings.newStatutoryReturnMapping("code-370", "label-777");
        try {
            item.moveTo(StatutoryReturnMappingStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnMappingStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StatutoryReturnMapping item = StatutoryReturnMappings.newStatutoryReturnMapping("code-370", "label-777");
        item.setStatus(StatutoryReturnMappingStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnMappingStatus.IDLE), "move");
    }
}
