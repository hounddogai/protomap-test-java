package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundNoticeTest {
    @Test
    void startsInNew() {
        FundNotice item = FundNotices.newFundNotice("code-369", "label-972");
        assertEquals(FundNoticeStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        FundNotice item = FundNotices.newFundNotice("code-369", "label-972");
        try {
            item.moveTo(FundNoticeStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundNoticeStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FundNotice item = FundNotices.newFundNotice("code-369", "label-972");
        item.setStatus(FundNoticeStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundNoticeStatus.NEW), "move");
    }
}
