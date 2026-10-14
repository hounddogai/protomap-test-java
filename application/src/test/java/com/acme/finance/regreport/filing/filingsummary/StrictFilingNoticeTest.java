package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingNoticeTest {
    @Test
    void startsInProposed() {
        StrictFilingNotice item = StrictFilingNotices.newStrictFilingNotice("code-698", "title-648");
        assertEquals(StrictFilingNoticeStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        StrictFilingNotice item = StrictFilingNotices.newStrictFilingNotice("code-698", "title-648");
        try {
            item.moveTo(StrictFilingNoticeStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictFilingNoticeStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StrictFilingNotice item = StrictFilingNotices.newStrictFilingNotice("code-698", "title-648");
        item.setStatus(StrictFilingNoticeStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictFilingNoticeStatus.PROPOSED), "move");
    }
}
