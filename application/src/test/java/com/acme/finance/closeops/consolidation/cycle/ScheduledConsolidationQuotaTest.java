package com.acme.finance.closeops.consolidation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationQuotaTest {
    @Test
    void startsInProposed() {
        ScheduledConsolidationQuota item = ScheduledConsolidationQuotas.newScheduledConsolidationQuota("code-22", "label-412");
        assertEquals(ScheduledConsolidationQuotaStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ScheduledConsolidationQuota item = ScheduledConsolidationQuotas.newScheduledConsolidationQuota("code-22", "label-412");
        try {
            item.moveTo(ScheduledConsolidationQuotaStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledConsolidationQuotaStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduledConsolidationQuota item = ScheduledConsolidationQuotas.newScheduledConsolidationQuota("code-22", "label-412");
        item.setStatus(ScheduledConsolidationQuotaStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledConsolidationQuotaStatus.PROPOSED), "move");
    }
}
