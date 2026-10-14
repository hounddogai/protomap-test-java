package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolMappingTest {
    @Test
    void startsInDraft() {
        PoolMapping item = PoolMappings.newPoolMapping("code-213", "label-524");
        assertEquals(PoolMappingStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PoolMapping item = PoolMappings.newPoolMapping("code-213", "label-524");
        try {
            item.moveTo(PoolMappingStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolMappingStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PoolMapping item = PoolMappings.newPoolMapping("code-213", "label-524");
        item.setStatus(PoolMappingStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolMappingStatus.DRAFT), "move");
    }
}
