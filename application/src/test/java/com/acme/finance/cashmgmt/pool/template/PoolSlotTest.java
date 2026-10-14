package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolSlotTest {
    @Test
    void startsInRequested() {
        PoolSlot item = PoolSlots.newPoolSlot("code-614", "title-691");
        assertEquals(PoolSlotStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PoolSlot item = PoolSlots.newPoolSlot("code-614", "title-691");
        try {
            item.moveTo(PoolSlotStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolSlotStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PoolSlot item = PoolSlots.newPoolSlot("code-614", "title-691");
        item.setStatus(PoolSlotStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolSlotStatus.REQUESTED), "move");
    }
}
