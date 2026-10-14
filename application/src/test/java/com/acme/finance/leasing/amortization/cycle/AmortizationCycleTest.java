package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationCycleTest {
    @Test
    void startsInRequested() {
        AmortizationCycle item = AmortizationCycles.newAmortizationCycle("code-390", "name-916");
        assertEquals(AmortizationCycleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AmortizationCycle item = AmortizationCycles.newAmortizationCycle("code-390", "name-916");
        try {
            item.moveTo(AmortizationCycleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationCycleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AmortizationCycle item = AmortizationCycles.newAmortizationCycle("code-390", "name-916");
        item.setStatus(AmortizationCycleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationCycleStatus.REQUESTED), "move");
    }
}
