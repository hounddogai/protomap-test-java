package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnVarianceTest {
    @Test
    void startsInPlanned() {
        TaxReturnVariance item = TaxReturnVariances.newTaxReturnVariance("code-311", "title-896");
        assertEquals(TaxReturnVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        TaxReturnVariance item = TaxReturnVariances.newTaxReturnVariance("code-311", "title-896");
        try {
            item.moveTo(TaxReturnVarianceStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnVarianceStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TaxReturnVariance item = TaxReturnVariances.newTaxReturnVariance("code-311", "title-896");
        item.setStatus(TaxReturnVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnVarianceStatus.PLANNED), "move");
    }
}
