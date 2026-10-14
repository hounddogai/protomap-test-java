package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledWithholdingNoticeTest {
    @Test
    void startsInCreated() {
        ScheduledWithholdingNotice item = ScheduledWithholdingNotices.newScheduledWithholdingNotice("code-399", "name-746");
        assertEquals(ScheduledWithholdingNoticeStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ScheduledWithholdingNotice item = ScheduledWithholdingNotices.newScheduledWithholdingNotice("code-399", "name-746");
        try {
            item.moveTo(ScheduledWithholdingNoticeStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledWithholdingNoticeStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduledWithholdingNotice item = ScheduledWithholdingNotices.newScheduledWithholdingNotice("code-399", "name-746");
        item.setStatus(ScheduledWithholdingNoticeStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledWithholdingNoticeStatus.CREATED), "move");
    }
}
