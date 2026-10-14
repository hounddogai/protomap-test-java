package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredAmortizationAuditTest {
    @Test
    void startsInCreated() {
        TieredAmortizationAudit item = TieredAmortizationAudits.newTieredAmortizationAudit("code-876", "title-505");
        assertEquals(TieredAmortizationAuditStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        TieredAmortizationAudit item = TieredAmortizationAudits.newTieredAmortizationAudit("code-876", "title-505");
        try {
            item.moveTo(TieredAmortizationAuditStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredAmortizationAuditStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TieredAmortizationAudit item = TieredAmortizationAudits.newTieredAmortizationAudit("code-876", "title-505");
        item.setStatus(TieredAmortizationAuditStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredAmortizationAuditStatus.CREATED), "move");
    }
}
