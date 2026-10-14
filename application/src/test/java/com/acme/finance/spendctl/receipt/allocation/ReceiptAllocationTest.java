package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptAllocationTest {
    @Test
    void startsInIdle() {
        ReceiptAllocation item = ReceiptAllocations.newReceiptAllocation("code-213", "title-497");
        assertEquals(ReceiptAllocationStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        ReceiptAllocation item = ReceiptAllocations.newReceiptAllocation("code-213", "title-497");
        try {
            item.moveTo(ReceiptAllocationStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptAllocationStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ReceiptAllocation item = ReceiptAllocations.newReceiptAllocation("code-213", "title-497");
        item.setStatus(ReceiptAllocationStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptAllocationStatus.IDLE), "move");
    }
}
