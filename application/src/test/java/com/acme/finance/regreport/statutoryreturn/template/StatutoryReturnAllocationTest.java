package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnAllocationTest {
    @Test
    void startsInDraft() {
        StatutoryReturnAllocation item = StatutoryReturnAllocations.newStatutoryReturnAllocation("code-302", "label-901");
        assertEquals(StatutoryReturnAllocationStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        StatutoryReturnAllocation item = StatutoryReturnAllocations.newStatutoryReturnAllocation("code-302", "label-901");
        try {
            item.moveTo(StatutoryReturnAllocationStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnAllocationStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StatutoryReturnAllocation item = StatutoryReturnAllocations.newStatutoryReturnAllocation("code-302", "label-901");
        item.setStatus(StatutoryReturnAllocationStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnAllocationStatus.DRAFT), "move");
    }
}
