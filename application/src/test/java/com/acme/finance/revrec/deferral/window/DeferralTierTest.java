package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralTierTest {
    @Test
    void startsInPlanned() {
        DeferralTier item = DeferralTiers.newDeferralTier("code-346", "title-627");
        assertEquals(DeferralTierStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        DeferralTier item = DeferralTiers.newDeferralTier("code-346", "title-627");
        try {
            item.moveTo(DeferralTierStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralTierStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DeferralTier item = DeferralTiers.newDeferralTier("code-346", "title-627");
        item.setStatus(DeferralTierStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralTierStatus.PLANNED), "move");
    }
}
