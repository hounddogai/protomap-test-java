package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPoolNoticeTest {
    @Test
    void startsInOpen() {
        TieredPoolNotice item = TieredPoolNotices.newTieredPoolNotice("code-334", "name-332");
        assertEquals(TieredPoolNoticeStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        TieredPoolNotice item = TieredPoolNotices.newTieredPoolNotice("code-334", "name-332");
        try {
            item.moveTo(TieredPoolNoticeStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredPoolNoticeStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TieredPoolNotice item = TieredPoolNotices.newTieredPoolNotice("code-334", "name-332");
        item.setStatus(TieredPoolNoticeStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredPoolNoticeStatus.OPEN), "move");
    }
}
