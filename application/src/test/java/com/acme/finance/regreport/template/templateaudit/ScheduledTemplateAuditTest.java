package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledTemplateAuditTest {
    @Test
    void startsInOpen() {
        ScheduledTemplateAudit item = ScheduledTemplateAudits.newScheduledTemplateAudit("code-948", "label-70");
        assertEquals(ScheduledTemplateAuditStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        ScheduledTemplateAudit item = ScheduledTemplateAudits.newScheduledTemplateAudit("code-948", "label-70");
        try {
            item.moveTo(ScheduledTemplateAuditStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledTemplateAuditStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ScheduledTemplateAudit item = ScheduledTemplateAudits.newScheduledTemplateAudit("code-948", "label-70");
        item.setStatus(ScheduledTemplateAuditStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledTemplateAuditStatus.OPEN), "move");
    }
}
