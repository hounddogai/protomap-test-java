package com.acme.finance.taxops.provision.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionQuotaTest {
    @Test
    void startsInPlanned() {
        ProvisionQuota item = ProvisionQuotas.newProvisionQuota("code-764", "label-453");
        assertEquals(ProvisionQuotaStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        ProvisionQuota item = ProvisionQuotas.newProvisionQuota("code-764", "label-453");
        try {
            item.moveTo(ProvisionQuotaStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionQuotaStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ProvisionQuota item = ProvisionQuotas.newProvisionQuota("code-764", "label-453");
        item.setStatus(ProvisionQuotaStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionQuotaStatus.PLANNED), "move");
    }
}
