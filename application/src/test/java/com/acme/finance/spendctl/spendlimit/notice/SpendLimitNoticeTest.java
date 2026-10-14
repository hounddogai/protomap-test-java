package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitNoticeTest {
    @Test
    void startsInDraft() {
        SpendLimitNotice item = SpendLimitNotices.newSpendLimitNotice("code-958", "name-895");
        assertEquals(SpendLimitNoticeStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        SpendLimitNotice item = SpendLimitNotices.newSpendLimitNotice("code-958", "name-895");
        try {
            item.moveTo(SpendLimitNoticeStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitNoticeStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SpendLimitNotice item = SpendLimitNotices.newSpendLimitNotice("code-958", "name-895");
        item.setStatus(SpendLimitNoticeStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitNoticeStatus.DRAFT), "move");
    }
}
