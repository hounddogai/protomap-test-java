package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavQuotaTest {
    @Test
    void startsInRequested() {
        NavQuota item = NavQuotas.newNavQuota("code-790", "label-12");
        assertEquals(NavQuotaStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        NavQuota item = NavQuotas.newNavQuota("code-790", "label-12");
        try {
            item.moveTo(NavQuotaStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NavQuotaStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        NavQuota item = NavQuotas.newNavQuota("code-790", "label-12");
        item.setStatus(NavQuotaStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NavQuotaStatus.REQUESTED), "move");
    }
}
