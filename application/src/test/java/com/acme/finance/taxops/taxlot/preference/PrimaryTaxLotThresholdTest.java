package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryTaxLotThresholdTest {
    @Test
    void startsInNew() {
        PrimaryTaxLotThreshold item = PrimaryTaxLotThresholds.newPrimaryTaxLotThreshold("code-882", "title-7");
        assertEquals(PrimaryTaxLotThresholdStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PrimaryTaxLotThreshold item = PrimaryTaxLotThresholds.newPrimaryTaxLotThreshold("code-882", "title-7");
        try {
            item.moveTo(PrimaryTaxLotThresholdStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryTaxLotThresholdStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PrimaryTaxLotThreshold item = PrimaryTaxLotThresholds.newPrimaryTaxLotThreshold("code-882", "title-7");
        item.setStatus(PrimaryTaxLotThresholdStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryTaxLotThresholdStatus.NEW), "move");
    }
}
