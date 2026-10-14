package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverTierTest {
    @Test
    void startsInNew() {
        DriverTier item = DriverTiers.newDriverTier("code-943", "title-142");
        assertEquals(DriverTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        DriverTier item = DriverTiers.newDriverTier("code-943", "title-142");
        try {
            item.moveTo(DriverTierStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverTierStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DriverTier item = DriverTiers.newDriverTier("code-943", "title-142");
        item.setStatus(DriverTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverTierStatus.NEW), "move");
    }
}
