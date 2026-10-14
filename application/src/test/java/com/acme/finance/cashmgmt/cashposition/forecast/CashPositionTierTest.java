package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionTierTest {
    @Test
    void startsInIdle() {
        CashPositionTier item = CashPositionTiers.newCashPositionTier("code-153", "name-376");
        assertEquals(CashPositionTierStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        CashPositionTier item = CashPositionTiers.newCashPositionTier("code-153", "name-376");
        try {
            item.moveTo(CashPositionTierStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionTierStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CashPositionTier item = CashPositionTiers.newCashPositionTier("code-153", "name-376");
        item.setStatus(CashPositionTierStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionTierStatus.IDLE), "move");
    }
}
