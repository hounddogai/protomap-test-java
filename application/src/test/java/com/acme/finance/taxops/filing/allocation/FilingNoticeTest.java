package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingNoticeTest {
    @Test
    void startsInIdle() {
        FilingNotice item = FilingNotices.newFilingNotice("code-539", "label-95");
        assertEquals(FilingNoticeStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        FilingNotice item = FilingNotices.newFilingNotice("code-539", "label-95");
        try {
            item.moveTo(FilingNoticeStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingNoticeStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FilingNotice item = FilingNotices.newFilingNotice("code-539", "label-95");
        item.setStatus(FilingNoticeStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingNoticeStatus.IDLE), "move");
    }
}
