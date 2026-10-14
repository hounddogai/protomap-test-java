package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolDigestTest {
    @Test
    void startsInDraft() {
        PoolDigest item = PoolDigests.newPoolDigest("code-445", "name-460");
        assertEquals(PoolDigestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PoolDigest item = PoolDigests.newPoolDigest("code-445", "name-460");
        try {
            item.moveTo(PoolDigestStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolDigestStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PoolDigest item = PoolDigests.newPoolDigest("code-445", "name-460");
        item.setStatus(PoolDigestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolDigestStatus.DRAFT), "move");
    }
}
