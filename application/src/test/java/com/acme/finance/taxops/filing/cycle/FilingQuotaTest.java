package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingQuotaTest {
    @Test
    void startsInRequested() {
        FilingQuota item = FilingQuotas.newFilingQuota("code-837", "title-728");
        assertEquals(FilingQuotaStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        FilingQuota item = FilingQuotas.newFilingQuota("code-837", "title-728");
        try {
            item.moveTo(FilingQuotaStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingQuotaStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FilingQuota item = FilingQuotas.newFilingQuota("code-837", "title-728");
        item.setStatus(FilingQuotaStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingQuotaStatus.REQUESTED), "move");
    }
}
