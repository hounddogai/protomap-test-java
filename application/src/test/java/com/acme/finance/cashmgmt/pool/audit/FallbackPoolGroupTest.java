package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPoolGroupTest {
    @Test
    void startsInDraft() {
        FallbackPoolGroup item = FallbackPoolGroups.newFallbackPoolGroup("code-867", "label-80");
        assertEquals(FallbackPoolGroupStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        FallbackPoolGroup item = FallbackPoolGroups.newFallbackPoolGroup("code-867", "label-80");
        try {
            item.moveTo(FallbackPoolGroupStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackPoolGroupStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        FallbackPoolGroup item = FallbackPoolGroups.newFallbackPoolGroup("code-867", "label-80");
        item.setStatus(FallbackPoolGroupStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackPoolGroupStatus.DRAFT), "move");
    }
}
