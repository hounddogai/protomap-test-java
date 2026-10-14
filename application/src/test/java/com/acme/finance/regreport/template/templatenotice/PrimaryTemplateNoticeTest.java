package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryTemplateNoticeTest {
    @Test
    void startsInCreated() {
        PrimaryTemplateNotice item = PrimaryTemplateNotices.newPrimaryTemplateNotice("code-410", "label-334");
        assertEquals(PrimaryTemplateNoticeStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PrimaryTemplateNotice item = PrimaryTemplateNotices.newPrimaryTemplateNotice("code-410", "label-334");
        try {
            item.moveTo(PrimaryTemplateNoticeStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryTemplateNoticeStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PrimaryTemplateNotice item = PrimaryTemplateNotices.newPrimaryTemplateNotice("code-410", "label-334");
        item.setStatus(PrimaryTemplateNoticeStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryTemplateNoticeStatus.CREATED), "move");
    }
}
