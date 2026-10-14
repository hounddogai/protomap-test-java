package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredContractQuotaTest {
    @Test
    void startsInRequested() {
        TieredContractQuota item = TieredContractQuotas.newTieredContractQuota("code-65", "label-222");
        assertEquals(TieredContractQuotaStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        TieredContractQuota item = TieredContractQuotas.newTieredContractQuota("code-65", "label-222");
        try {
            item.moveTo(TieredContractQuotaStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredContractQuotaStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TieredContractQuota item = TieredContractQuotas.newTieredContractQuota("code-65", "label-222");
        item.setStatus(TieredContractQuotaStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredContractQuotaStatus.REQUESTED), "move");
    }
}
