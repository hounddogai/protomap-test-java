package com.acme.finance.cashmgmt.sweep.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientSweepOverrideTest {
    @Test
    void startsInNew() {
        LenientSweepOverride item = LenientSweepOverrides.newLenientSweepOverride("code-980", "name-887");
        assertEquals(LenientSweepOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        LenientSweepOverride item = LenientSweepOverrides.newLenientSweepOverride("code-980", "name-887");
        try {
            item.moveTo(LenientSweepOverrideStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientSweepOverrideStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientSweepOverride item = LenientSweepOverrides.newLenientSweepOverride("code-980", "name-887");
        item.setStatus(LenientSweepOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientSweepOverrideStatus.NEW), "move");
    }
}
