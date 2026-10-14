package com.acme.finance.leasing.amortization.amortizationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultAmortizationCycleTest {
    @Test
    void startsInIdle() {
        DefaultAmortizationCycle item = DefaultAmortizationCycles.newDefaultAmortizationCycle("code-81", "name-620");
        assertEquals(DefaultAmortizationCycleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        DefaultAmortizationCycle item = DefaultAmortizationCycles.newDefaultAmortizationCycle("code-81", "name-620");
        try {
            item.moveTo(DefaultAmortizationCycleStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultAmortizationCycleStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DefaultAmortizationCycle item = DefaultAmortizationCycles.newDefaultAmortizationCycle("code-81", "name-620");
        item.setStatus(DefaultAmortizationCycleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultAmortizationCycleStatus.IDLE), "move");
    }
}
