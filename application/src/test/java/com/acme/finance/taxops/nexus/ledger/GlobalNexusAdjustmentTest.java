package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalNexusAdjustmentTest {
    @Test
    void startsInPlanned() {
        GlobalNexusAdjustment item = GlobalNexusAdjustments.newGlobalNexusAdjustment("code-332", "name-669");
        assertEquals(GlobalNexusAdjustmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        GlobalNexusAdjustment item = GlobalNexusAdjustments.newGlobalNexusAdjustment("code-332", "name-669");
        try {
            item.moveTo(GlobalNexusAdjustmentStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalNexusAdjustmentStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalNexusAdjustment item = GlobalNexusAdjustments.newGlobalNexusAdjustment("code-332", "name-669");
        item.setStatus(GlobalNexusAdjustmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalNexusAdjustmentStatus.PLANNED), "move");
    }
}
