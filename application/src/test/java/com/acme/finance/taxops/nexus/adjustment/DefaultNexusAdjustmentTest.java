package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultNexusAdjustmentTest {
    @Test
    void startsInRequested() {
        DefaultNexusAdjustment item = DefaultNexusAdjustments.newDefaultNexusAdjustment("code-349", "name-758");
        assertEquals(DefaultNexusAdjustmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        DefaultNexusAdjustment item = DefaultNexusAdjustments.newDefaultNexusAdjustment("code-349", "name-758");
        try {
            item.moveTo(DefaultNexusAdjustmentStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultNexusAdjustmentStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        DefaultNexusAdjustment item = DefaultNexusAdjustments.newDefaultNexusAdjustment("code-349", "name-758");
        item.setStatus(DefaultNexusAdjustmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultNexusAdjustmentStatus.REQUESTED), "move");
    }
}
