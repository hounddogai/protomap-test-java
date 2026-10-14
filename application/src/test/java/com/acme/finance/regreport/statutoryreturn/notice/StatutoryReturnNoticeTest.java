package com.acme.finance.regreport.statutoryreturn.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnNoticeTest {
    @Test
    void startsInNew() {
        StatutoryReturnNotice item = StatutoryReturnNotices.newStatutoryReturnNotice("code-303", "name-976");
        assertEquals(StatutoryReturnNoticeStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        StatutoryReturnNotice item = StatutoryReturnNotices.newStatutoryReturnNotice("code-303", "name-976");
        try {
            item.moveTo(StatutoryReturnNoticeStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnNoticeStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StatutoryReturnNotice item = StatutoryReturnNotices.newStatutoryReturnNotice("code-303", "name-976");
        item.setStatus(StatutoryReturnNoticeStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnNoticeStatus.NEW), "move");
    }
}
