package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedScheduleBundleTest {
    @Test
    void startsInOpen() {
        CappedScheduleBundle item = CappedScheduleBundles.newCappedScheduleBundle("code-115", "title-391");
        assertEquals(CappedScheduleBundleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        CappedScheduleBundle item = CappedScheduleBundles.newCappedScheduleBundle("code-115", "title-391");
        try {
            item.moveTo(CappedScheduleBundleStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedScheduleBundleStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedScheduleBundle item = CappedScheduleBundles.newCappedScheduleBundle("code-115", "title-391");
        item.setStatus(CappedScheduleBundleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedScheduleBundleStatus.OPEN), "move");
    }
}
