package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredLiquidityScoreTest {
    @Test
    void startsInPlanned() {
        TieredLiquidityScore item = TieredLiquidityScores.newTieredLiquidityScore("code-231", "title-516");
        assertEquals(TieredLiquidityScoreStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        TieredLiquidityScore item = TieredLiquidityScores.newTieredLiquidityScore("code-231", "title-516");
        try {
            item.moveTo(TieredLiquidityScoreStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredLiquidityScoreStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TieredLiquidityScore item = TieredLiquidityScores.newTieredLiquidityScore("code-231", "title-516");
        item.setStatus(TieredLiquidityScoreStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredLiquidityScoreStatus.PLANNED), "move");
    }
}
