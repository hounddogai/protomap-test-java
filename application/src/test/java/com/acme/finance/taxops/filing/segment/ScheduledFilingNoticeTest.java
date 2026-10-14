package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledFilingNoticeTest {
    @Test
    void startsInProposed() {
        ScheduledFilingNotice item = ScheduledFilingNotices.newScheduledFilingNotice("code-824", "label-857");
        assertEquals(ScheduledFilingNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ScheduledFilingNotice item = ScheduledFilingNotices.newScheduledFilingNotice("code-824", "label-857");
        try {
            item.moveTo(ScheduledFilingNoticeStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledFilingNoticeStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduledFilingNotice item = ScheduledFilingNotices.newScheduledFilingNotice("code-824", "label-857");
        item.setStatus(ScheduledFilingNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledFilingNoticeStatus.PROPOSED), "move");
    }
}
