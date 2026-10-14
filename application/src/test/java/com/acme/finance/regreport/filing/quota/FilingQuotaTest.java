package com.acme.finance.regreport.filing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingQuotaTest {
    @Test
    void startsInNew() {
        FilingQuota item = FilingQuotas.newFilingQuota("code-844", "name-900");
        assertEquals(FilingQuotaStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        FilingQuota item = FilingQuotas.newFilingQuota("code-844", "name-900");
        try {
            item.moveTo(FilingQuotaStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingQuotaStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FilingQuota item = FilingQuotas.newFilingQuota("code-844", "name-900");
        item.setStatus(FilingQuotaStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingQuotaStatus.NEW), "move");
    }
}
