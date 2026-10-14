package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalScheduleNoticeTest {
    @Test
    void startsInOpen() {
        SeasonalScheduleNotice item = SeasonalScheduleNotices.newSeasonalScheduleNotice("code-458", "label-794");
        assertEquals(SeasonalScheduleNoticeStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        SeasonalScheduleNotice item = SeasonalScheduleNotices.newSeasonalScheduleNotice("code-458", "label-794");
        try {
            item.moveTo(SeasonalScheduleNoticeStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalScheduleNoticeStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SeasonalScheduleNotice item = SeasonalScheduleNotices.newSeasonalScheduleNotice("code-458", "label-794");
        item.setStatus(SeasonalScheduleNoticeStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalScheduleNoticeStatus.OPEN), "move");
    }
}
