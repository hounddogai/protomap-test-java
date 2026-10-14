package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLiquidityLedgerTest {
    @Test
    void startsInPlanned() {
        GlobalLiquidityLedger item = GlobalLiquidityLedgers.newGlobalLiquidityLedger("code-629", "label-461");
        assertEquals(GlobalLiquidityLedgerStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        GlobalLiquidityLedger item = GlobalLiquidityLedgers.newGlobalLiquidityLedger("code-629", "label-461");
        try {
            item.moveTo(GlobalLiquidityLedgerStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalLiquidityLedgerStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalLiquidityLedger item = GlobalLiquidityLedgers.newGlobalLiquidityLedger("code-629", "label-461");
        item.setStatus(GlobalLiquidityLedgerStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalLiquidityLedgerStatus.PLANNED), "move");
    }
}
