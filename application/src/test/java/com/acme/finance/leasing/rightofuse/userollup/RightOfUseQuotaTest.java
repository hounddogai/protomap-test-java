package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseQuotaTest {
    @Test
    void startsInPlanned() {
        RightOfUseQuota item = RightOfUseQuotas.newRightOfUseQuota("code-439", "title-907");
        assertEquals(RightOfUseQuotaStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        RightOfUseQuota item = RightOfUseQuotas.newRightOfUseQuota("code-439", "title-907");
        try {
            item.moveTo(RightOfUseQuotaStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseQuotaStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RightOfUseQuota item = RightOfUseQuotas.newRightOfUseQuota("code-439", "title-907");
        item.setStatus(RightOfUseQuotaStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseQuotaStatus.PLANNED), "move");
    }
}
