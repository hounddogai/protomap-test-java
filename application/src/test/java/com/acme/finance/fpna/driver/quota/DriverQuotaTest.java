package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverQuotaTest {
    @Test
    void startsInDraft() {
        DriverQuota item = DriverQuotas.newDriverQuota("code-934", "title-524");
        assertEquals(DriverQuotaStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        DriverQuota item = DriverQuotas.newDriverQuota("code-934", "title-524");
        try {
            item.moveTo(DriverQuotaStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverQuotaStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DriverQuota item = DriverQuotas.newDriverQuota("code-934", "title-524");
        item.setStatus(DriverQuotaStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverQuotaStatus.DRAFT), "move");
    }
}
