package com.acme.finance.fpna.driver.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDriverNoticeTest {
    @Test
    void startsInRequested() {
        GlobalDriverNotice item = GlobalDriverNotices.newGlobalDriverNotice("code-775", "label-247");
        assertEquals(GlobalDriverNoticeStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        GlobalDriverNotice item = GlobalDriverNotices.newGlobalDriverNotice("code-775", "label-247");
        try {
            item.moveTo(GlobalDriverNoticeStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalDriverNoticeStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalDriverNotice item = GlobalDriverNotices.newGlobalDriverNotice("code-775", "label-247");
        item.setStatus(GlobalDriverNoticeStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalDriverNoticeStatus.REQUESTED), "move");
    }
}
