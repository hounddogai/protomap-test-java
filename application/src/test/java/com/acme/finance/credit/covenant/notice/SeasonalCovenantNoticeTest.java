package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCovenantNoticeTest {
    @Test
    void startsInRequested() {
        SeasonalCovenantNotice item = SeasonalCovenantNotices.newSeasonalCovenantNotice("code-478", "name-76");
        assertEquals(SeasonalCovenantNoticeStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        SeasonalCovenantNotice item = SeasonalCovenantNotices.newSeasonalCovenantNotice("code-478", "name-76");
        try {
            item.moveTo(SeasonalCovenantNoticeStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalCovenantNoticeStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SeasonalCovenantNotice item = SeasonalCovenantNotices.newSeasonalCovenantNotice("code-478", "name-76");
        item.setStatus(SeasonalCovenantNoticeStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalCovenantNoticeStatus.REQUESTED), "move");
    }
}
