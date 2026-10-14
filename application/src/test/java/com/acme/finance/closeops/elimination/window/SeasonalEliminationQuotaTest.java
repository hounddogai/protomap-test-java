package com.acme.finance.closeops.elimination.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalEliminationQuotaTest {
    @Test
    void startsInPlanned() {
        SeasonalEliminationQuota item = SeasonalEliminationQuotas.newSeasonalEliminationQuota("code-285", "name-513");
        assertEquals(SeasonalEliminationQuotaStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        SeasonalEliminationQuota item = SeasonalEliminationQuotas.newSeasonalEliminationQuota("code-285", "name-513");
        try {
            item.moveTo(SeasonalEliminationQuotaStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalEliminationQuotaStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SeasonalEliminationQuota item = SeasonalEliminationQuotas.newSeasonalEliminationQuota("code-285", "name-513");
        item.setStatus(SeasonalEliminationQuotaStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalEliminationQuotaStatus.PLANNED), "move");
    }
}
