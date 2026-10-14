package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingDriverTierTest {
    @Test
    void startsInCreated() {
        RollingDriverTier item = RollingDriverTiers.newRollingDriverTier("code-221", "title-537");
        assertEquals(RollingDriverTierStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RollingDriverTier item = RollingDriverTiers.newRollingDriverTier("code-221", "title-537");
        try {
            item.moveTo(RollingDriverTierStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingDriverTierStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingDriverTier item = RollingDriverTiers.newRollingDriverTier("code-221", "title-537");
        item.setStatus(RollingDriverTierStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingDriverTierStatus.CREATED), "move");
    }
}
