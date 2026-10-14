package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySweepTierTest {
    @Test
    void startsInIdle() {
        PrimarySweepTier item = PrimarySweepTiers.newPrimarySweepTier("code-319", "label-173");
        assertEquals(PrimarySweepTierStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PrimarySweepTier item = PrimarySweepTiers.newPrimarySweepTier("code-319", "label-173");
        try {
            item.moveTo(PrimarySweepTierStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimarySweepTierStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimarySweepTier item = PrimarySweepTiers.newPrimarySweepTier("code-319", "label-173");
        item.setStatus(PrimarySweepTierStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimarySweepTierStatus.IDLE), "move");
    }
}
