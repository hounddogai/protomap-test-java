package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingAllocationTest {
    @Test
    void startsInDraft() {
        BillingAllocation item = BillingAllocations.newBillingAllocation("code-890", "title-203");
        assertEquals(BillingAllocationStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        BillingAllocation item = BillingAllocations.newBillingAllocation("code-890", "title-203");
        try {
            item.moveTo(BillingAllocationStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingAllocationStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BillingAllocation item = BillingAllocations.newBillingAllocation("code-890", "title-203");
        item.setStatus(BillingAllocationStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingAllocationStatus.DRAFT), "move");
    }
}
