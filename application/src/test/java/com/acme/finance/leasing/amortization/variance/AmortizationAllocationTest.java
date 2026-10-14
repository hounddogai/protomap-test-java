package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationAllocationTest {
    @Test
    void startsInPlanned() {
        AmortizationAllocation item = AmortizationAllocations.newAmortizationAllocation("code-273", "title-59");
        assertEquals(AmortizationAllocationStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        AmortizationAllocation item = AmortizationAllocations.newAmortizationAllocation("code-273", "title-59");
        try {
            item.moveTo(AmortizationAllocationStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationAllocationStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AmortizationAllocation item = AmortizationAllocations.newAmortizationAllocation("code-273", "title-59");
        item.setStatus(AmortizationAllocationStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationAllocationStatus.PLANNED), "move");
    }
}
