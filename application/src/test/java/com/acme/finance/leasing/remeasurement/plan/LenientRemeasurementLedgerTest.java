package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRemeasurementLedgerTest {
    @Test
    void startsInDraft() {
        LenientRemeasurementLedger item = LenientRemeasurementLedgers.newLenientRemeasurementLedger("code-681", "label-149");
        assertEquals(LenientRemeasurementLedgerStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        LenientRemeasurementLedger item = LenientRemeasurementLedgers.newLenientRemeasurementLedger("code-681", "label-149");
        try {
            item.moveTo(LenientRemeasurementLedgerStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientRemeasurementLedgerStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LenientRemeasurementLedger item = LenientRemeasurementLedgers.newLenientRemeasurementLedger("code-681", "label-149");
        item.setStatus(LenientRemeasurementLedgerStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientRemeasurementLedgerStatus.DRAFT), "move");
    }
}
