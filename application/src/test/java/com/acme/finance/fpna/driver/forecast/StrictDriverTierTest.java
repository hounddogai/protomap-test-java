package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictDriverTierTest {
    @Test
    void startsInNew() {
        StrictDriverTier item = StrictDriverTiers.newStrictDriverTier("code-811", "name-960");
        assertEquals(StrictDriverTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        StrictDriverTier item = StrictDriverTiers.newStrictDriverTier("code-811", "name-960");
        try {
            item.moveTo(StrictDriverTierStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictDriverTierStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictDriverTier item = StrictDriverTiers.newStrictDriverTier("code-811", "name-960");
        item.setStatus(StrictDriverTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictDriverTierStatus.NEW), "move");
    }
}
