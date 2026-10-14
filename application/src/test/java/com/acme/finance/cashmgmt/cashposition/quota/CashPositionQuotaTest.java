package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionQuotaTest {
    @Test
    void startsInIdle() {
        CashPositionQuota item = CashPositionQuotas.newCashPositionQuota("code-645", "title-557");
        assertEquals(CashPositionQuotaStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        CashPositionQuota item = CashPositionQuotas.newCashPositionQuota("code-645", "title-557");
        try {
            item.moveTo(CashPositionQuotaStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionQuotaStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CashPositionQuota item = CashPositionQuotas.newCashPositionQuota("code-645", "title-557");
        item.setStatus(CashPositionQuotaStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionQuotaStatus.IDLE), "move");
    }
}
