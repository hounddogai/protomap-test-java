package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundAuditTest {
    @Test
    void startsInPlanned() {
        FundAudit item = FundAudits.newFundAudit("code-316", "name-322");
        assertEquals(FundAuditStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        FundAudit item = FundAudits.newFundAudit("code-316", "name-322");
        try {
            item.moveTo(FundAuditStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundAuditStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FundAudit item = FundAudits.newFundAudit("code-316", "name-322");
        item.setStatus(FundAuditStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundAuditStatus.PLANNED), "move");
    }
}
