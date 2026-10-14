package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualBaselineTest {
    @Test
    void startsInPlanned() {
        AccrualBaseline item = AccrualBaselines.newAccrualBaseline("code-701", "name-992");
        assertEquals(AccrualBaselineStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        AccrualBaseline item = AccrualBaselines.newAccrualBaseline("code-701", "name-992");
        try {
            item.moveTo(AccrualBaselineStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualBaselineStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AccrualBaseline item = AccrualBaselines.newAccrualBaseline("code-701", "name-992");
        item.setStatus(AccrualBaselineStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualBaselineStatus.PLANNED), "move");
    }
}
