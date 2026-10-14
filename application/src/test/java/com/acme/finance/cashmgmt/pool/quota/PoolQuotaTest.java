package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolQuotaTest {
    @Test
    void startsInRequested() {
        PoolQuota item = PoolQuotas.newPoolQuota("code-690", "label-450");
        assertEquals(PoolQuotaStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        PoolQuota item = PoolQuotas.newPoolQuota("code-690", "label-450");
        try {
            item.moveTo(PoolQuotaStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolQuotaStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PoolQuota item = PoolQuotas.newPoolQuota("code-690", "label-450");
        item.setStatus(PoolQuotaStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolQuotaStatus.REQUESTED), "move");
    }
}
