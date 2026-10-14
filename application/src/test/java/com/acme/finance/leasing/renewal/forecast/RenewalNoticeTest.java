package com.acme.finance.leasing.renewal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalNoticeTest {
    @Test
    void startsInOpen() {
        RenewalNotice item = RenewalNotices.newRenewalNotice("code-415", "title-64");
        assertEquals(RenewalNoticeStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        RenewalNotice item = RenewalNotices.newRenewalNotice("code-415", "title-64");
        try {
            item.moveTo(RenewalNoticeStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalNoticeStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RenewalNotice item = RenewalNotices.newRenewalNotice("code-415", "title-64");
        item.setStatus(RenewalNoticeStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalNoticeStatus.OPEN), "move");
    }
}
