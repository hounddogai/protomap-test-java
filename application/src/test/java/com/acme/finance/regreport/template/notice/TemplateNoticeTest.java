package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateNoticeTest {
    @Test
    void startsInIdle() {
        TemplateNotice item = TemplateNotices.newTemplateNotice("code-810", "title-279");
        assertEquals(TemplateNoticeStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        TemplateNotice item = TemplateNotices.newTemplateNotice("code-810", "title-279");
        try {
            item.moveTo(TemplateNoticeStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateNoticeStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TemplateNotice item = TemplateNotices.newTemplateNotice("code-810", "title-279");
        item.setStatus(TemplateNoticeStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateNoticeStatus.IDLE), "move");
    }
}
