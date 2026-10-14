package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveFundAuditTest {
    @Test
    void startsInIdle() {
        AdaptiveFundAudit item = AdaptiveFundAudits.newAdaptiveFundAudit("code-276", "name-241");
        assertEquals(AdaptiveFundAuditStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        AdaptiveFundAudit item = AdaptiveFundAudits.newAdaptiveFundAudit("code-276", "name-241");
        try {
            item.moveTo(AdaptiveFundAuditStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveFundAuditStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AdaptiveFundAudit item = AdaptiveFundAudits.newAdaptiveFundAudit("code-276", "name-241");
        item.setStatus(AdaptiveFundAuditStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveFundAuditStatus.IDLE), "move");
    }
}
