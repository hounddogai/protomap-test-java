package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityProfileTest {
    @Test
    void startsInOpen() {
        LiquidityProfile item = LiquidityProfiles.newLiquidityProfile("code-650", "title-979");
        assertEquals(LiquidityProfileStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        LiquidityProfile item = LiquidityProfiles.newLiquidityProfile("code-650", "title-979");
        try {
            item.moveTo(LiquidityProfileStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityProfileStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LiquidityProfile item = LiquidityProfiles.newLiquidityProfile("code-650", "title-979");
        item.setStatus(LiquidityProfileStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityProfileStatus.OPEN), "move");
    }
}
