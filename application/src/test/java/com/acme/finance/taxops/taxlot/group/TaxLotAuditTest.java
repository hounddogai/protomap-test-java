package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotAuditTest {
    @Test
    void startsInNew() {
        TaxLotAudit item = TaxLotAudits.newTaxLotAudit("code-367", "name-557");
        assertEquals(TaxLotAuditStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        TaxLotAudit item = TaxLotAudits.newTaxLotAudit("code-367", "name-557");
        try {
            item.moveTo(TaxLotAuditStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotAuditStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TaxLotAudit item = TaxLotAudits.newTaxLotAudit("code-367", "name-557");
        item.setStatus(TaxLotAuditStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotAuditStatus.NEW), "move");
    }
}
