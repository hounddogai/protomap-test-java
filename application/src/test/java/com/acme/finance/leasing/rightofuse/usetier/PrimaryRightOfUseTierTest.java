package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseTierTest {
    @Test
    void startsInIdle() {
        PrimaryRightOfUseTier item = PrimaryRightOfUseTiers.newPrimaryRightOfUseTier("code-607", "title-164");
        assertEquals(PrimaryRightOfUseTierStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        PrimaryRightOfUseTier item = PrimaryRightOfUseTiers.newPrimaryRightOfUseTier("code-607", "title-164");
        try {
            item.moveTo(PrimaryRightOfUseTierStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryRightOfUseTierStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryRightOfUseTier item = PrimaryRightOfUseTiers.newPrimaryRightOfUseTier("code-607", "title-164");
        item.setStatus(PrimaryRightOfUseTierStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryRightOfUseTierStatus.IDLE), "move");
    }
}
