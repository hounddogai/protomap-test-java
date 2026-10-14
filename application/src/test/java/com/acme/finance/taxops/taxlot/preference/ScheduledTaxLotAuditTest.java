package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledTaxLotAuditTest {
    @Test
    void startsInOpen() {
        ScheduledTaxLotAudit item = ScheduledTaxLotAudits.newScheduledTaxLotAudit("code-100", "title-884");
        assertEquals(ScheduledTaxLotAuditStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ScheduledTaxLotAudit item = ScheduledTaxLotAudits.newScheduledTaxLotAudit("code-100", "title-884");
        try {
            item.moveTo(ScheduledTaxLotAuditStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledTaxLotAuditStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ScheduledTaxLotAudit item = ScheduledTaxLotAudits.newScheduledTaxLotAudit("code-100", "title-884");
        item.setStatus(ScheduledTaxLotAuditStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledTaxLotAuditStatus.OPEN), "move");
    }
}
