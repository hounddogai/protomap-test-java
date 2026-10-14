package com.acme.finance.cashmgmt.liquidity.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityDraftTest {
    @Test
    void startsInRequested() {
        LiquidityDraft item = LiquidityDrafts.newLiquidityDraft("code-249", "name-335");
        assertEquals(LiquidityDraftStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LiquidityDraft item = LiquidityDrafts.newLiquidityDraft("code-249", "name-335");
        try {
            item.moveTo(LiquidityDraftStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityDraftStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LiquidityDraft item = LiquidityDrafts.newLiquidityDraft("code-249", "name-335");
        item.setStatus(LiquidityDraftStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityDraftStatus.REQUESTED), "move");
    }
}
