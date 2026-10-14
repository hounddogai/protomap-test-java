package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyReceiptAllocationTest {
    @Test
    void startsInCreated() {
        LegacyReceiptAllocation item = LegacyReceiptAllocations.newLegacyReceiptAllocation("code-903", "label-407");
        assertEquals(LegacyReceiptAllocationStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LegacyReceiptAllocation item = LegacyReceiptAllocations.newLegacyReceiptAllocation("code-903", "label-407");
        try {
            item.moveTo(LegacyReceiptAllocationStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyReceiptAllocationStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LegacyReceiptAllocation item = LegacyReceiptAllocations.newLegacyReceiptAllocation("code-903", "label-407");
        item.setStatus(LegacyReceiptAllocationStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyReceiptAllocationStatus.CREATED), "move");
    }
}
