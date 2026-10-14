package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityDigestTest {
    @Test
    void startsInCreated() {
        LiquidityDigest item = LiquidityDigests.newLiquidityDigest("code-838", "label-106");
        assertEquals(LiquidityDigestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        LiquidityDigest item = LiquidityDigests.newLiquidityDigest("code-838", "label-106");
        try {
            item.moveTo(LiquidityDigestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityDigestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LiquidityDigest item = LiquidityDigests.newLiquidityDigest("code-838", "label-106");
        item.setStatus(LiquidityDigestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityDigestStatus.CREATED), "move");
    }
}
