package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseQuotaTest {
    @Test
    void startsInIdle() {
        PrimaryRightOfUseQuota item = PrimaryRightOfUseQuotas.newPrimaryRightOfUseQuota("code-553", "label-917");
        assertEquals(PrimaryRightOfUseQuotaStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        PrimaryRightOfUseQuota item = PrimaryRightOfUseQuotas.newPrimaryRightOfUseQuota("code-553", "label-917");
        try {
            item.moveTo(PrimaryRightOfUseQuotaStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryRightOfUseQuotaStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryRightOfUseQuota item = PrimaryRightOfUseQuotas.newPrimaryRightOfUseQuota("code-553", "label-917");
        item.setStatus(PrimaryRightOfUseQuotaStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryRightOfUseQuotaStatus.IDLE), "move");
    }
}
