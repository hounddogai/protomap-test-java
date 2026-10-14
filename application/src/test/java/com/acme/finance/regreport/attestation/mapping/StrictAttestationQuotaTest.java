package com.acme.finance.regreport.attestation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAttestationQuotaTest {
    @Test
    void startsInPlanned() {
        StrictAttestationQuota item = StrictAttestationQuotas.newStrictAttestationQuota("code-151", "title-453");
        assertEquals(StrictAttestationQuotaStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        StrictAttestationQuota item = StrictAttestationQuotas.newStrictAttestationQuota("code-151", "title-453");
        try {
            item.moveTo(StrictAttestationQuotaStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictAttestationQuotaStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StrictAttestationQuota item = StrictAttestationQuotas.newStrictAttestationQuota("code-151", "title-453");
        item.setStatus(StrictAttestationQuotaStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictAttestationQuotaStatus.PLANNED), "move");
    }
}
