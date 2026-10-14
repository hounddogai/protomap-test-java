package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementNoticeTest {
    @Test
    void startsInCreated() {
        BankStatementNotice item = BankStatementNotices.newBankStatementNotice("code-714", "title-282");
        assertEquals(BankStatementNoticeStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        BankStatementNotice item = BankStatementNotices.newBankStatementNotice("code-714", "title-282");
        try {
            item.moveTo(BankStatementNoticeStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementNoticeStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BankStatementNotice item = BankStatementNotices.newBankStatementNotice("code-714", "title-282");
        item.setStatus(BankStatementNoticeStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementNoticeStatus.CREATED), "move");
    }
}
