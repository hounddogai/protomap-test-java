package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledReconciliationGroupTest {
    @Test
    void startsInNew() {
        ScheduledReconciliationGroup item = ScheduledReconciliationGroups.newScheduledReconciliationGroup("code-756", "title-415");
        assertEquals(ScheduledReconciliationGroupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ScheduledReconciliationGroup item = ScheduledReconciliationGroups.newScheduledReconciliationGroup("code-756", "title-415");
        try {
            item.moveTo(ScheduledReconciliationGroupStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledReconciliationGroupStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScheduledReconciliationGroup item = ScheduledReconciliationGroups.newScheduledReconciliationGroup("code-756", "title-415");
        item.setStatus(ScheduledReconciliationGroupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledReconciliationGroupStatus.NEW), "move");
    }
}
