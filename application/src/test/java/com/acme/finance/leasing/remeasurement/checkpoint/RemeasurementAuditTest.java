package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementAuditTest {
    @Test
    void startsInDraft() {
        RemeasurementAudit item = RemeasurementAudits.newRemeasurementAudit("code-492", "name-681");
        assertEquals(RemeasurementAuditStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RemeasurementAudit item = RemeasurementAudits.newRemeasurementAudit("code-492", "name-681");
        try {
            item.moveTo(RemeasurementAuditStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementAuditStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RemeasurementAudit item = RemeasurementAudits.newRemeasurementAudit("code-492", "name-681");
        item.setStatus(RemeasurementAuditStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementAuditStatus.DRAFT), "move");
    }
}
