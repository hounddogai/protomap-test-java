package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusQuotaTest {
    @Test
    void startsInRequested() {
        NexusQuota item = NexusQuotas.newNexusQuota("code-579", "name-688");
        assertEquals(NexusQuotaStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        NexusQuota item = NexusQuotas.newNexusQuota("code-579", "name-688");
        try {
            item.moveTo(NexusQuotaStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(NexusQuotaStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        NexusQuota item = NexusQuotas.newNexusQuota("code-579", "name-688");
        item.setStatus(NexusQuotaStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(NexusQuotaStatus.REQUESTED), "move");
    }
}
