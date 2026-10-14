package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientTaxLotAuditTest {
    @Test
    void startsInNew() {
        LenientTaxLotAudit item = LenientTaxLotAudits.newLenientTaxLotAudit("code-777", "name-59");
        assertEquals(LenientTaxLotAuditStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        LenientTaxLotAudit item = LenientTaxLotAudits.newLenientTaxLotAudit("code-777", "name-59");
        try {
            item.moveTo(LenientTaxLotAuditStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientTaxLotAuditStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientTaxLotAudit item = LenientTaxLotAudits.newLenientTaxLotAudit("code-777", "name-59");
        item.setStatus(LenientTaxLotAuditStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientTaxLotAuditStatus.NEW), "move");
    }
}
