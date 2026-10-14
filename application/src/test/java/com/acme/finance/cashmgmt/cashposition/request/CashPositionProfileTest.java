package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionProfileTest {
    @Test
    void startsInPlanned() {
        CashPositionProfile item = CashPositionProfiles.newCashPositionProfile("code-578", "name-746");
        assertEquals(CashPositionProfileStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        CashPositionProfile item = CashPositionProfiles.newCashPositionProfile("code-578", "name-746");
        try {
            item.moveTo(CashPositionProfileStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionProfileStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CashPositionProfile item = CashPositionProfiles.newCashPositionProfile("code-578", "name-746");
        item.setStatus(CashPositionProfileStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionProfileStatus.PLANNED), "move");
    }
}
