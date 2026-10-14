package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepOverrideTest {
    @Test
    void startsInNew() {
        SweepOverride item = SweepOverrides.newSweepOverride("code-209", "title-67");
        assertEquals(SweepOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        SweepOverride item = SweepOverrides.newSweepOverride("code-209", "title-67");
        try {
            item.moveTo(SweepOverrideStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepOverrideStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SweepOverride item = SweepOverrides.newSweepOverride("code-209", "title-67");
        item.setStatus(SweepOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepOverrideStatus.NEW), "move");
    }
}
