package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineQuotaTest {
    @Test
    void startsInIdle() {
        CreditLineQuota item = CreditLineQuotas.newCreditLineQuota("code-297", "title-790");
        assertEquals(CreditLineQuotaStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        CreditLineQuota item = CreditLineQuotas.newCreditLineQuota("code-297", "title-790");
        try {
            item.moveTo(CreditLineQuotaStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineQuotaStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CreditLineQuota item = CreditLineQuotas.newCreditLineQuota("code-297", "title-790");
        item.setStatus(CreditLineQuotaStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineQuotaStatus.IDLE), "move");
    }
}
