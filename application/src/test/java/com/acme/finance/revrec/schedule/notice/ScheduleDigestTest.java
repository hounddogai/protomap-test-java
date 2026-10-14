package com.acme.finance.revrec.schedule.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleDigestTest {
    @Test
    void startsInProposed() {
        ScheduleDigest item = ScheduleDigests.newScheduleDigest("code-981", "label-907");
        assertEquals(ScheduleDigestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ScheduleDigest item = ScheduleDigests.newScheduleDigest("code-981", "label-907");
        try {
            item.moveTo(ScheduleDigestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleDigestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduleDigest item = ScheduleDigests.newScheduleDigest("code-981", "label-907");
        item.setStatus(ScheduleDigestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleDigestStatus.PROPOSED), "move");
    }
}
