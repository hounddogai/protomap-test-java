package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseTierTest {
    @Test
    void startsInRequested() {
        RightOfUseTier item = RightOfUseTiers.newRightOfUseTier("code-493", "name-747");
        assertEquals(RightOfUseTierStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        RightOfUseTier item = RightOfUseTiers.newRightOfUseTier("code-493", "name-747");
        try {
            item.moveTo(RightOfUseTierStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseTierStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RightOfUseTier item = RightOfUseTiers.newRightOfUseTier("code-493", "name-747");
        item.setStatus(RightOfUseTierStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseTierStatus.REQUESTED), "move");
    }
}
