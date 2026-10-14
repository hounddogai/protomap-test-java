package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralNoticeTest {
    @Test
    void startsInNew() {
        DeferralNotice item = DeferralNotices.newDeferralNotice("code-91", "label-533");
        assertEquals(DeferralNoticeStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        DeferralNotice item = DeferralNotices.newDeferralNotice("code-91", "label-533");
        try {
            item.moveTo(DeferralNoticeStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralNoticeStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DeferralNotice item = DeferralNotices.newDeferralNotice("code-91", "label-533");
        item.setStatus(DeferralNoticeStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralNoticeStatus.NEW), "move");
    }
}
