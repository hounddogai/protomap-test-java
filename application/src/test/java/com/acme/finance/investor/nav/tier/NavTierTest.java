package com.acme.finance.investor.nav.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavTierTest {
    @Test
    void startsInNew() {
        NavTier item = NavTiers.newNavTier("code-780", "label-309");
        assertEquals(NavTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        NavTier item = NavTiers.newNavTier("code-780", "label-309");
        try {
            item.moveTo(NavTierStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavTierStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        NavTier item = NavTiers.newNavTier("code-780", "label-309");
        item.setStatus(NavTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavTierStatus.NEW), "move");
    }
}
