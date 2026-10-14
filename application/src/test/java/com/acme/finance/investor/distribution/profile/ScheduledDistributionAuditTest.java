package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledDistributionAuditTest {
    @Test
    void startsInPlanned() {
        ScheduledDistributionAudit item = ScheduledDistributionAudits.newScheduledDistributionAudit("code-360", "label-995");
        assertEquals(ScheduledDistributionAuditStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ScheduledDistributionAudit item = ScheduledDistributionAudits.newScheduledDistributionAudit("code-360", "label-995");
        try {
            item.moveTo(ScheduledDistributionAuditStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledDistributionAuditStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduledDistributionAudit item = ScheduledDistributionAudits.newScheduledDistributionAudit("code-360", "label-995");
        item.setStatus(ScheduledDistributionAuditStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledDistributionAuditStatus.PLANNED), "move");
    }
}
