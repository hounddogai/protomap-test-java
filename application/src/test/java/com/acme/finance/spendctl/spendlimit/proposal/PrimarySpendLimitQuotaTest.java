package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySpendLimitQuotaTest {
    @Test
    void startsInIdle() {
        PrimarySpendLimitQuota item = PrimarySpendLimitQuotas.newPrimarySpendLimitQuota("code-437", "name-273");
        assertEquals(PrimarySpendLimitQuotaStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        PrimarySpendLimitQuota item = PrimarySpendLimitQuotas.newPrimarySpendLimitQuota("code-437", "name-273");
        try {
            item.moveTo(PrimarySpendLimitQuotaStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimarySpendLimitQuotaStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimarySpendLimitQuota item = PrimarySpendLimitQuotas.newPrimarySpendLimitQuota("code-437", "name-273");
        item.setStatus(PrimarySpendLimitQuotaStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimarySpendLimitQuotaStatus.IDLE), "move");
    }
}
