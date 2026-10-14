package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCovenantTargetTest {
    @Test
    void startsInIdle() {
        LegacyCovenantTarget item = LegacyCovenantTargets.newLegacyCovenantTarget("code-139", "title-532");
        assertEquals(LegacyCovenantTargetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        LegacyCovenantTarget item = LegacyCovenantTargets.newLegacyCovenantTarget("code-139", "title-532");
        try {
            item.moveTo(LegacyCovenantTargetStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyCovenantTargetStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LegacyCovenantTarget item = LegacyCovenantTargets.newLegacyCovenantTarget("code-139", "title-532");
        item.setStatus(LegacyCovenantTargetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyCovenantTargetStatus.IDLE), "move");
    }
}
