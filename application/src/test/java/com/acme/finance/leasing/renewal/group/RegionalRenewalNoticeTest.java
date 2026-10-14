package com.acme.finance.leasing.renewal.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalRenewalNoticeTest {
    @Test
    void startsInNew() {
        RegionalRenewalNotice item = RegionalRenewalNotices.newRegionalRenewalNotice("code-20", "title-987");
        assertEquals(RegionalRenewalNoticeStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RegionalRenewalNotice item = RegionalRenewalNotices.newRegionalRenewalNotice("code-20", "title-987");
        try {
            item.moveTo(RegionalRenewalNoticeStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalRenewalNoticeStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RegionalRenewalNotice item = RegionalRenewalNotices.newRegionalRenewalNotice("code-20", "title-987");
        item.setStatus(RegionalRenewalNoticeStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalRenewalNoticeStatus.NEW), "move");
    }
}
