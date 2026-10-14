package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementLedgerTest {
    @Test
    void startsInDraft() {
        WeightedRemeasurementLedger item = WeightedRemeasurementLedgers.newWeightedRemeasurementLedger("code-716", "name-989");
        assertEquals(WeightedRemeasurementLedgerStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        WeightedRemeasurementLedger item = WeightedRemeasurementLedgers.newWeightedRemeasurementLedger("code-716", "name-989");
        try {
            item.moveTo(WeightedRemeasurementLedgerStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedRemeasurementLedgerStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedRemeasurementLedger item = WeightedRemeasurementLedgers.newWeightedRemeasurementLedger("code-716", "name-989");
        item.setStatus(WeightedRemeasurementLedgerStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedRemeasurementLedgerStatus.DRAFT), "move");
    }
}
