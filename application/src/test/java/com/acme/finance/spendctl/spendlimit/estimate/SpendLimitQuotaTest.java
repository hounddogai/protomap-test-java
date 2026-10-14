package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitQuotaTest {
    @Test
    void startsInCreated() {
        SpendLimitQuota item = SpendLimitQuotas.newSpendLimitQuota("code-520", "name-213");
        assertEquals(SpendLimitQuotaStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        SpendLimitQuota item = SpendLimitQuotas.newSpendLimitQuota("code-520", "name-213");
        try {
            item.moveTo(SpendLimitQuotaStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitQuotaStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        SpendLimitQuota item = SpendLimitQuotas.newSpendLimitQuota("code-520", "name-213");
        item.setStatus(SpendLimitQuotaStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitQuotaStatus.CREATED), "move");
    }
}
