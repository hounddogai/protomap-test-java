package com.acme.finance.regreport.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAuditTest {
    @Test
    void startsInOpen() {
        FilingAudit item = FilingAudits.newFilingAudit("code-819", "name-121");
        assertEquals(FilingAuditStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        FilingAudit item = FilingAudits.newFilingAudit("code-819", "name-121");
        try {
            item.moveTo(FilingAuditStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingAuditStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FilingAudit item = FilingAudits.newFilingAudit("code-819", "name-121");
        item.setStatus(FilingAuditStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingAuditStatus.OPEN), "move");
    }
}
