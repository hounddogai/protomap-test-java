package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnThresholdTest {
    @Test
    void startsInPlanned() {
        TaxReturnThreshold item = TaxReturnThresholds.newTaxReturnThreshold("code-487", "label-979");
        assertEquals(TaxReturnThresholdStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        TaxReturnThreshold item = TaxReturnThresholds.newTaxReturnThreshold("code-487", "label-979");
        try {
            item.moveTo(TaxReturnThresholdStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnThresholdStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TaxReturnThreshold item = TaxReturnThresholds.newTaxReturnThreshold("code-487", "label-979");
        item.setStatus(TaxReturnThresholdStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnThresholdStatus.PLANNED), "move");
    }
}
