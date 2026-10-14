package com.acme.finance.leasing.amortization.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationAuditTest {
    @Test
    void startsInNew() {
        AmortizationAudit item = AmortizationAudits.newAmortizationAudit("code-814", "title-53");
        assertEquals(AmortizationAuditStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        AmortizationAudit item = AmortizationAudits.newAmortizationAudit("code-814", "title-53");
        try {
            item.moveTo(AmortizationAuditStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationAuditStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        AmortizationAudit item = AmortizationAudits.newAmortizationAudit("code-814", "title-53");
        item.setStatus(AmortizationAuditStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationAuditStatus.NEW), "move");
    }
}
