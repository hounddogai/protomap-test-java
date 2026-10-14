package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceAuditTest {
    @Test
    void startsInRequested() {
        StandalonePriceAudit item = StandalonePriceAudits.newStandalonePriceAudit("code-600", "title-700");
        assertEquals(StandalonePriceAuditStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        StandalonePriceAudit item = StandalonePriceAudits.newStandalonePriceAudit("code-600", "title-700");
        try {
            item.moveTo(StandalonePriceAuditStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceAuditStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        StandalonePriceAudit item = StandalonePriceAudits.newStandalonePriceAudit("code-600", "title-700");
        item.setStatus(StandalonePriceAuditStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceAuditStatus.REQUESTED), "move");
    }
}
