package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackSweepOverrideTest {
    @Test
    void startsInDraft() {
        FallbackSweepOverride item = FallbackSweepOverrides.newFallbackSweepOverride("code-487", "name-522");
        assertEquals(FallbackSweepOverrideStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        FallbackSweepOverride item = FallbackSweepOverrides.newFallbackSweepOverride("code-487", "name-522");
        try {
            item.moveTo(FallbackSweepOverrideStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackSweepOverrideStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FallbackSweepOverride item = FallbackSweepOverrides.newFallbackSweepOverride("code-487", "name-522");
        item.setStatus(FallbackSweepOverrideStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackSweepOverrideStatus.DRAFT), "move");
    }
}
