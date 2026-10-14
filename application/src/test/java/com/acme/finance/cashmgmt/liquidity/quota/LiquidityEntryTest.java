package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityEntryTest {
    @Test
    void startsInRequested() {
        LiquidityEntry item = LiquidityEntries.newLiquidityEntry("code-888", "title-526");
        assertEquals(LiquidityEntryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LiquidityEntry item = LiquidityEntries.newLiquidityEntry("code-888", "title-526");
        try {
            item.moveTo(LiquidityEntryStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityEntryStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LiquidityEntry item = LiquidityEntries.newLiquidityEntry("code-888", "title-526");
        item.setStatus(LiquidityEntryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityEntryStatus.REQUESTED), "move");
    }
}
