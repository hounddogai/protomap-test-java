package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualTierTest {
    @Test
    void startsInNew() {
        AccrualTier item = AccrualTiers.newAccrualTier("code-982", "name-993");
        assertEquals(AccrualTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        AccrualTier item = AccrualTiers.newAccrualTier("code-982", "name-993");
        try {
            item.moveTo(AccrualTierStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualTierStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AccrualTier item = AccrualTiers.newAccrualTier("code-982", "name-993");
        item.setStatus(AccrualTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualTierStatus.NEW), "move");
    }
}
