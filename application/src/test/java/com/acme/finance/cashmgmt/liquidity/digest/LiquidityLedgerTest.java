package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityLedgerTest {
    @Test
    void startsInProposed() {
        LiquidityLedger item = LiquidityLedgers.newLiquidityLedger("code-561", "title-324");
        assertEquals(LiquidityLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LiquidityLedger item = LiquidityLedgers.newLiquidityLedger("code-561", "title-324");
        try {
            item.moveTo(LiquidityLedgerStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityLedgerStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LiquidityLedger item = LiquidityLedgers.newLiquidityLedger("code-561", "title-324");
        item.setStatus(LiquidityLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityLedgerStatus.PROPOSED), "move");
    }
}
