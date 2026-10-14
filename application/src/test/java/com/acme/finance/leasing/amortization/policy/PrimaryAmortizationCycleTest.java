package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryAmortizationCycleTest {
    @Test
    void startsInCreated() {
        PrimaryAmortizationCycle item = PrimaryAmortizationCycles.newPrimaryAmortizationCycle("code-435", "title-432");
        assertEquals(PrimaryAmortizationCycleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PrimaryAmortizationCycle item = PrimaryAmortizationCycles.newPrimaryAmortizationCycle("code-435", "title-432");
        try {
            item.moveTo(PrimaryAmortizationCycleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryAmortizationCycleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PrimaryAmortizationCycle item = PrimaryAmortizationCycles.newPrimaryAmortizationCycle("code-435", "title-432");
        item.setStatus(PrimaryAmortizationCycleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryAmortizationCycleStatus.CREATED), "move");
    }
}
