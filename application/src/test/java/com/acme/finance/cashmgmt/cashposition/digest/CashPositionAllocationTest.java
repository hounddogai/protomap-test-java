package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionAllocationTest {
    @Test
    void startsInRequested() {
        CashPositionAllocation item = CashPositionAllocations.newCashPositionAllocation("code-288", "label-812");
        assertEquals(CashPositionAllocationStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        CashPositionAllocation item = CashPositionAllocations.newCashPositionAllocation("code-288", "label-812");
        try {
            item.moveTo(CashPositionAllocationStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionAllocationStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CashPositionAllocation item = CashPositionAllocations.newCashPositionAllocation("code-288", "label-812");
        item.setStatus(CashPositionAllocationStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionAllocationStatus.REQUESTED), "move");
    }
}
