package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAuditTest {
    @Test
    void startsInNew() {
        TemplateAudit item = TemplateAudits.newTemplateAudit("code-57", "name-100");
        assertEquals(TemplateAuditStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        TemplateAudit item = TemplateAudits.newTemplateAudit("code-57", "name-100");
        try {
            item.moveTo(TemplateAuditStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateAuditStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TemplateAudit item = TemplateAudits.newTemplateAudit("code-57", "name-100");
        item.setStatus(TemplateAuditStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateAuditStatus.NEW), "move");
    }
}
