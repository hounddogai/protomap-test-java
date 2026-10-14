package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationQuotaTest {
    @Test
    void startsInProposed() {
        AmortizationQuota item = AmortizationQuotas.newAmortizationQuota("code-886", "label-963");
        assertEquals(AmortizationQuotaStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        AmortizationQuota item = AmortizationQuotas.newAmortizationQuota("code-886", "label-963");
        try {
            item.moveTo(AmortizationQuotaStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationQuotaStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AmortizationQuota item = AmortizationQuotas.newAmortizationQuota("code-886", "label-963");
        item.setStatus(AmortizationQuotaStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationQuotaStatus.PROPOSED), "move");
    }
}
