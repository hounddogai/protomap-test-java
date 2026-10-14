package com.acme.finance.revrec.contract.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalContractQuotaTest {
    @Test
    void startsInRequested() {
        GlobalContractQuota item = GlobalContractQuotas.newGlobalContractQuota("code-448", "label-696");
        assertEquals(GlobalContractQuotaStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        GlobalContractQuota item = GlobalContractQuotas.newGlobalContractQuota("code-448", "label-696");
        try {
            item.moveTo(GlobalContractQuotaStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalContractQuotaStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        GlobalContractQuota item = GlobalContractQuotas.newGlobalContractQuota("code-448", "label-696");
        item.setStatus(GlobalContractQuotaStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalContractQuotaStatus.REQUESTED), "move");
    }
}
