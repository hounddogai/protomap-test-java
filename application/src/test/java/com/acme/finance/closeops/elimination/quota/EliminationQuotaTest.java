package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationQuotaTest {
    @Test
    void startsInNew() {
        EliminationQuota item = EliminationQuotas.newEliminationQuota("code-783", "name-622");
        assertEquals(EliminationQuotaStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        EliminationQuota item = EliminationQuotas.newEliminationQuota("code-783", "name-622");
        try {
            item.moveTo(EliminationQuotaStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationQuotaStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        EliminationQuota item = EliminationQuotas.newEliminationQuota("code-783", "name-622");
        item.setStatus(EliminationQuotaStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationQuotaStatus.NEW), "move");
    }
}
