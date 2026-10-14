package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingNoticeTest {
    @Test
    void startsInProposed() {
        FilingNotice item = FilingNotices.newFilingNotice("code-558", "name-563");
        assertEquals(FilingNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FilingNotice item = FilingNotices.newFilingNotice("code-558", "name-563");
        try {
            item.moveTo(FilingNoticeStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingNoticeStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FilingNotice item = FilingNotices.newFilingNotice("code-558", "name-563");
        item.setStatus(FilingNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingNoticeStatus.PROPOSED), "move");
    }
}
