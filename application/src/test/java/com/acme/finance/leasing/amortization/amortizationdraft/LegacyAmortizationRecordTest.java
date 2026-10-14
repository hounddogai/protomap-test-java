package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAmortizationRecordTest {
    @Test
    void startsInIdle() {
        LegacyAmortizationRecord item = LegacyAmortizationRecords.newLegacyAmortizationRecord("code-732", "title-509");
        assertEquals(LegacyAmortizationRecordStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        LegacyAmortizationRecord item = LegacyAmortizationRecords.newLegacyAmortizationRecord("code-732", "title-509");
        try {
            item.moveTo(LegacyAmortizationRecordStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyAmortizationRecordStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LegacyAmortizationRecord item = LegacyAmortizationRecords.newLegacyAmortizationRecord("code-732", "title-509");
        item.setStatus(LegacyAmortizationRecordStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyAmortizationRecordStatus.IDLE), "move");
    }
}
